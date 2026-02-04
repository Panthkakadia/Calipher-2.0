# 🚀 CALCIPHER 2.0 - Complete Implementation Guide

## 📋 Table of Contents
1. [Quick Start](#quick-start)
2. [Phase 1: Foundation Setup](#phase-1-foundation-setup)
3. [Phase 2: Core Backend Implementation](#phase-2-core-backend-implementation)
4. [Phase 3: Strategy Engines](#phase-3-strategy-engines)
5. [Phase 4: Frontend Development](#phase-4-frontend-development)
6. [Phase 5: Integration & Testing](#phase-5-integration--testing)
7. [Phase 6: Advanced Features](#phase-6-advanced-features)
8. [Deployment](#deployment)

---

## Quick Start

### Prerequisites
- Java 21+
- Node.js 18+
- Docker & Docker Compose
- PostgreSQL 16
- Redis 7
- Apache Kafka (optional, for learning features)

### 30-Second Setup
```bash
# Clone and setup
git clone <your-repo>
cd calcipher-2.0

# Start infrastructure
docker-compose up -d

# Build backend
cd backend
mvn clean install

# Build frontend
cd ../frontend
npm install
npm run dev

# Backend will run on http://localhost:8080
# Frontend will run on http://localhost:3000
```

---

## Phase 1: Foundation Setup (Week 1)

### Step 1.1: Infrastructure Setup

#### Create docker-compose.yml
```yaml
version: '3.8'

services:
  postgres:
    image: postgres:16-alpine
    container_name: calcipher-postgres
    environment:
      POSTGRES_DB: calcipher
      POSTGRES_USER: calcipher
      POSTGRES_PASSWORD: changeme
    ports:
      - "5432:5432"
    volumes:
      - postgres-data:/var/lib/postgresql/data
      - ./backend/db/init.sql:/docker-entrypoint-initdb.d/init.sql
    healthcheck:
      test: ["CMD-SHELL", "pg_isready -U calcipher"]
      interval: 10s
      timeout: 5s
      retries: 5

  redis:
    image: redis:7-alpine
    container_name: calcipher-redis
    ports:
      - "6379:6379"
    command: redis-server --appendonly yes
    volumes:
      - redis-data:/data

  kafka:
    image: confluentinc/cp-kafka:latest
    container_name: calcipher-kafka
    depends_on:
      - zookeeper
    ports:
      - "9092:9092"
    environment:
      KAFKA_BROKER_ID: 1
      KAFKA_ZOOKEEPER_CONNECT: zookeeper:2181
      KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://localhost:9092
      KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR: 1

  zookeeper:
    image: confluentinc/cp-zookeeper:latest
    container_name: calcipher-zookeeper
    ports:
      - "2181:2181"
    environment:
      ZOOKEEPER_CLIENT_PORT: 2181
      ZOOKEEPER_TICK_TIME: 2000

volumes:
  postgres-data:
  redis-data:
```

#### Initialize Database Schema
```sql
-- backend/db/init.sql
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Questions table
CREATE TABLE questions (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    text TEXT NOT NULL,
    subject VARCHAR(100),
    difficulty_level INTEGER CHECK (difficulty_level BETWEEN 1 AND 5),
    question_type VARCHAR(50),
    metadata JSONB DEFAULT '{}',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_questions_subject ON questions(subject);
CREATE INDEX idx_questions_difficulty ON questions(difficulty_level);

-- Question options
CREATE TABLE question_options (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    question_id UUID NOT NULL REFERENCES questions(id) ON DELETE CASCADE,
    option_text TEXT NOT NULL,
    option_label CHAR(1) NOT NULL,
    is_correct BOOLEAN DEFAULT FALSE,
    explanation TEXT,
    metadata JSONB DEFAULT '{}'
);

CREATE INDEX idx_options_question ON question_options(question_id);

-- Strategy predictions
CREATE TABLE strategy_predictions (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    question_id UUID NOT NULL REFERENCES questions(id) ON DELETE CASCADE,
    strategy_type VARCHAR(50) NOT NULL,
    predicted_option CHAR(1) NOT NULL,
    confidence_score DECIMAL(5,4) CHECK (confidence_score BETWEEN 0 AND 1),
    reasoning JSONB DEFAULT '{}',
    execution_time_ms INTEGER,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_predictions_question ON strategy_predictions(question_id);
CREATE INDEX idx_predictions_strategy ON strategy_predictions(strategy_type);

-- Ensemble decisions
CREATE TABLE ensemble_decisions (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    question_id UUID NOT NULL REFERENCES questions(id) ON DELETE CASCADE,
    selected_option CHAR(1) NOT NULL,
    confidence_score DECIMAL(5,4) CHECK (confidence_score BETWEEN 0 AND 1),
    consensus_level DECIMAL(5,4),
    strategy_votes JSONB NOT NULL,
    explanation JSONB DEFAULT '{}',
    user_id UUID,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_decisions_question ON ensemble_decisions(question_id);
CREATE INDEX idx_decisions_user ON ensemble_decisions(user_id);

-- User profiles
CREATE TABLE user_profiles (
    user_id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    username VARCHAR(100) UNIQUE,
    email VARCHAR(255) UNIQUE,
    subject_performance JSONB DEFAULT '{}',
    strategy_weights JSONB DEFAULT '{}',
    knowledge_graph JSONB DEFAULT '{}',
    total_questions INTEGER DEFAULT 0,
    overall_accuracy DECIMAL(5,4),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Learned patterns
CREATE TABLE learned_patterns (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    pattern_type VARCHAR(100) NOT NULL,
    pattern_signature JSONB NOT NULL,
    success_rate DECIMAL(5,4),
    occurrence_count INTEGER DEFAULT 1,
    contexts JSONB DEFAULT '[]',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_patterns_type ON learned_patterns(pattern_type);

-- Question analytics
CREATE TABLE question_analytics (
    question_id UUID PRIMARY KEY REFERENCES questions(id) ON DELETE CASCADE,
    total_attempts INTEGER DEFAULT 0,
    correct_predictions INTEGER DEFAULT 0,
    accuracy_rate DECIMAL(5,4),
    avg_confidence DECIMAL(5,4),
    strategy_performance JSONB DEFAULT '{}',
    difficulty_adjustment DECIMAL(3,2) DEFAULT 1.0,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Create updated_at trigger function
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ language 'plpgsql';

-- Apply triggers
CREATE TRIGGER update_questions_updated_at BEFORE UPDATE ON questions
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_user_profiles_updated_at BEFORE UPDATE ON user_profiles
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_learned_patterns_updated_at BEFORE UPDATE ON learned_patterns
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();
```

### Step 1.2: Project Structure Creation

```bash
#!/bin/bash
# create-structure.sh

echo "Creating Calcipher 2.0 project structure..."

# Backend structure
mkdir -p backend/{common,api-gateway,ensemble-service,learning-service}/src/main/{java/com/calcipher,resources}
mkdir -p backend/strategy-engines/{bayesian-reasoner,nlp-semantic-analyzer,game-theory-optimizer,psychometric-pattern,structural-coherence,knowledge-graph-reasoner,meta-learning-adaptive}/src/main/{java/com/calcipher/strategy,resources}

# Frontend structure
mkdir -p frontend/{app,components,lib,public,styles}
mkdir -p frontend/components/{analysis,dashboard,visualizations,ui,layout}
mkdir -p frontend/lib/{api,hooks,store,utils,types}

echo "✅ Project structure created!"
```

---

## Phase 2: Core Backend Implementation (Weeks 2-3)

### Step 2.1: Common Models

Already created in `CommonModels.java`. Copy to:
```
backend/common/src/main/java/com/calcipher/common/model/
```

### Step 2.2: API Gateway - Main Controller

```java
// backend/api-gateway/src/main/java/com/calcipher/gateway/controller/AnalysisController.java

package com.calcipher.gateway.controller;

import com.calcipher.common.model.*;
import com.calcipher.gateway.service.OrchestrationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@Slf4j
@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Configure properly in production
public class AnalysisController {

    private the OrchestrationService orchestrationService;

    @PostMapping("/analyze")
    public ResponseEntity<AnalysisResponse> analyzeQuestion(
        @Valid @RequestBody AnalysisRequest request
    ) {
        log.info("Received analysis request for question: {}", request.getQuestion().getId());
        
        try {
            AnalysisResponse response = orchestrationService.orchestrateAnalysis(request);
            log.info("Analysis completed successfully");
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            log.error("Error during analysis", e);
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/strategies/performance")
    public ResponseEntity<StrategyPerformanceResponse> getStrategyPerformance(
        @RequestParam(required = false) String userId,
        @RequestParam(defaultValue = "30d") String timeframe
    ) {
        log.info("Fetching strategy performance for user: {}, timeframe: {}", userId, timeframe);
        
        var performance = orchestrationService.getStrategyPerformance(userId, timeframe);
        return ResponseEntity.ok(performance);
    }

    @GetMapping("/users/{userId}/analytics")
    public ResponseEntity<UserAnalytics> getUserAnalytics(
        @PathVariable String userId
    ) {
        log.info("Fetching analytics for user: {}", userId);
        
        var analytics = orchestrationService.getUserAnalytics(userId);
        return ResponseEntity.ok(analytics);
    }
}
```

### Step 2.3: Orchestration Service

```java
// backend/api-gateway/src/main/java/com/calcipher/gateway/service/OrchestrationService.java

package com.calcipher.gateway.service;

import com.calcipher.common.model.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrchestrationService {

    private final WebClient.Builder webClientBuilder;
    private final ResponseBuilderService responseBuilder;
    
    // Strategy service URLs (configure in application.yml)
    private static final Map<String, String> STRATEGY_URLS = Map.of(
        "bayesian", "http://localhost:8081",
        "nlp", "http://localhost:8082",
        "gametheory", "http://localhost:8083",
        "psychometric", "http://localhost:8084",
        "structural", "http://localhost:8085",
        "knowledge", "http://localhost:8086",
        "metalearning", "http://localhost:8087"
    );

    public AnalysisResponse orchestrateAnalysis(AnalysisRequest request) {
        long startTime = System.currentTimeMillis();
        
        log.info("Starting orchestration for question: {}", request.getQuestion().getId());
        
        // Execute all strategies in parallel
        List<CompletableFuture<StrategyPrediction>> futures = STRATEGY_URLS.entrySet()
            .stream()
            .map(entry -> executeStrategy(entry.getKey(), entry.getValue(), request.getQuestion()))
            .collect(Collectors.toList());
        
        // Wait for all strategies to complete (with timeout)
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]))
            .orTimeout(10, java.util.concurrent.TimeUnit.SECONDS)
            .join();
        
        // Collect results
        List<StrategyPrediction> predictions = futures.stream()
            .map(CompletableFuture::join)
            .filter(Objects::nonNull)
            .collect(Collectors.toList());
        
        log.info("Received {} strategy predictions", predictions.size());
        
        // Call ensemble service to make final decision
        EnrichedAnswer finalAnswer = callEnsembleService(predictions, request.getQuestion());
        
        // Build response
        long totalTime = System.currentTimeMillis() - startTime;
        
        return responseBuilder.buildResponse(
            finalAnswer,
            predictions,
            totalTime
        );
    }
    
    private CompletableFuture<StrategyPrediction> executeStrategy(
        String strategyName,
        String baseUrl,
        Question question
    ) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                WebClient client = webClientBuilder.baseUrl(baseUrl).build();
                
                return client.post()
                    .uri("/api/predict")
                    .bodyValue(question)
                    .retrieve()
                    .bodyToMono(StrategyPrediction.class)
                    .timeout(Duration.ofSeconds(5))
                    .block();
                    
            } catch (Exception e) {
                log.error("Error executing strategy {}: {}", strategyName, e.getMessage());
                return null;
            }
        });
    }
    
    private EnrichedAnswer callEnsembleService(
        List<StrategyPrediction> predictions,
        Question question
    ) {
        WebClient client = webClientBuilder
            .baseUrl("http://localhost:8090")
            .build();
        
        Map<String, Object> request = Map.of(
            "predictions", predictions,
            "question", question
        );
        
        return client.post()
            .uri("/api/ensemble/decide")
            .bodyValue(request)
            .retrieve()
            .bodyToMono(EnrichedAnswer.class)
            .block();
    }

    public StrategyPerformanceResponse getStrategyPerformance(String userId, String timeframe) {
        // Implementation to fetch from database
        return new StrategyPerformanceResponse();
    }

    public UserAnalytics getUserAnalytics(String userId) {
        // Implementation to fetch user analytics
        return new UserAnalytics();
    }
}
```

---

## Phase 3: Strategy Engines (Weeks 4-5)

### Step 3.1: Bayesian Strategy (Already Created)

The BayesianEngine.java is already created. Place it in:
```
backend/strategy-engines/bayesian-reasoner/src/main/java/com/calcipher/strategy/bayesian/
```

### Step 3.2: Create REST Controller for Bayesian Strategy

```java
// BayesianController.java

package com.calcipher.strategy.bayesian.controller;

import com.calcipher.common.model.*;
import com.calcipher.strategy.bayesian.BayesianEngine;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BayesianController {

    private final BayesianEngine bayesianEngine;

    @PostMapping("/predict")
    public StrategyPrediction predict(@RequestBody Question question) {
        return bayesianEngine.predict(question);
    }
}
```

### Step 3.3: NLP Semantic Analyzer Template

```java
// backend/strategy-engines/nlp-semantic-analyzer/src/main/java/com/calcipher/strategy/nlp/SemanticAnalyzer.java

package com.calcipher.strategy.nlp;

import com.calcipher.common.model.*;
import opennlp.tools.sentdetect.*;
import opennlp.tools.tokenize.*;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SemanticAnalyzer {

    public StrategyPrediction predict(Question question) {
        long startTime = System.currentTimeMillis();
        
        // 1. Tokenize question and options
        Map<String, List<String>> tokens = tokenizeAll(question);
        
        // 2. Calculate semantic similarity
        Map<String, Double> similarities = calculateSemanticSimilarity(
            question.getText(),
            question.getOptions()
        );
        
        // 3. Analyze keyword overlap
        Map<String, Integer> keywordScores = analyzeKeywordOverlap(tokens);
        
        // 4. Select best option
        String bestOption = selectBestOption(similarities, keywordScores);
        
        // 5. Calculate confidence
        double confidence = calculateConfidence(similarities, bestOption);
        
        // 6. Build reasoning
        StrategyReasoning reasoning = buildReasoning(
            similarities,
            keywordScores,
            bestOption
        );
        
        long executionTime = System.currentTimeMillis() - startTime;
        
        return StrategyPrediction.builder()
            .strategyName("SemanticAnalyzer")
            .predictedOption(bestOption)
            .confidence(ConfidenceScore.builder()
                .overall(confidence)
                .perOption(similarities)
                .build())
            .reasoning(reasoning)
            .executionTimeMs(executionTime)
            .build();
    }

    private Map<String, List<String>> tokenizeAll(Question question) {
        // Implementation: tokenize question and all options
        // Use OpenNLP for proper tokenization
        return new HashMap<>();
    }

    private Map<String, Double> calculateSemanticSimilarity(
        String questionText,
        List<QuestionOption> options
    ) {
        Map<String, Double> similarities = new HashMap<>();
        
        for (QuestionOption option : options) {
            // Calculate cosine similarity between question and option
            // Could use word embeddings or TF-IDF
            double similarity = computeSimilarity(questionText, option.getText());
            similarities.put(option.getLabel(), similarity);
        }
        
        return similarities;
    }

    private double computeSimilarity(String text1, String text2) {
        // Simplified - in real implementation use word embeddings
        Set<String> words1 = new HashSet<>(Arrays.asList(text1.toLowerCase().split("\\s+")));
        Set<String> words2 = new HashSet<>(Arrays.asList(text2.toLowerCase().split("\\s+")));
        
        Set<String> intersection = new HashSet<>(words1);
        intersection.retainAll(words2);
        
        Set<String> union = new HashSet<>(words1);
        union.addAll(words2);
        
        return union.isEmpty() ? 0.0 : (double) intersection.size() / union.size();
    }

    private Map<String, Integer> analyzeKeywordOverlap(Map<String, List<String>> tokens) {
        // Analyze which options have most keyword overlap with question
        return new HashMap<>();
    }

    private String selectBestOption(
        Map<String, Double> similarities,
        Map<String, Integer> keywordScores
    ) {
        return similarities.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse("A");
    }

    private double calculateConfidence(Map<String, Double> similarities, String bestOption) {
        double bestScore = similarities.get(bestOption);
        double avgScore = similarities.values().stream()
            .mapToDouble(Double::doubleValue)
            .average()
            .orElse(0.0);
        
        // Confidence based on how much better the best option is
        return Math.min(1.0, bestScore / Math.max(avgScore, 0.1));
    }

    private StrategyReasoning buildReasoning(
        Map<String, Double> similarities,
        Map<String, Integer> keywordScores,
        String bestOption
    ) {
        return StrategyReasoning.builder()
            .summary(String.format(
                "Semantic analysis indicates Option %s with %.0f%% similarity",
                bestOption, similarities.get(bestOption) * 100
            ))
            .keyFactors(List.of(
                "High semantic similarity to question",
                "Strong keyword overlap detected"
            ))
            .build();
    }
}
```

### Step 3.4: Application Properties for Each Strategy

```yaml
# application.yml (for each strategy service)
spring:
  application:
    name: ${STRATEGY_NAME}-service

server:
  port: ${SERVER_PORT}

logging:
  level:
    com.calcipher: DEBUG
```

---

## Phase 4: Frontend Development (Weeks 6-7)

### Step 4.1: Main Analysis Page

```typescript
// frontend/app/(main)/analyze/page.tsx

'use client';

import { useState } from 'react';
import { QuestionInput } from '@/components/analysis/QuestionInput';
import { RealTimeReasoningViz } from '@/components/analysis/RealTimeReasoningViz';
import { ExplanationPanel } from '@/components/analysis/ExplanationPanel';
import { useAnalysis } from '@/lib/hooks/useAnalysis';
import { useAnalysisStore } from '@/lib/store/analysisStore';

export default function AnalyzePage() {
  const { analyze, isLoading } = useAnalysis();
  const { strategyResults, finalAnswer } = useAnalysisStore();

  const handleAnalyze = async (question: any) => {
    await analyze(question);
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-slate-950 via-slate-900 to-slate-950">
      <div className="max-w-7xl mx-auto px-4 py-12">
        {/* Header */}
        <div className="text-center mb-12">
          <h1 className="text-6xl font-black bg-gradient-to-r from-cyan-400 via-purple-400 to-pink-400 bg-clip-text text-transparent mb-4">
            CALCIPHER 2.0
          </h1>
          <p className="text-xl text-slate-400 max-w-2xl mx-auto">
            Revolutionary Question Intelligence System powered by 7 AI reasoning strategies
          </p>
        </div>

        {/* Question Input */}
        <div className="mb-8">
          <QuestionInput onAnalyze={handleAnalyze} isLoading={isLoading} />
        </div>

        {/* Real-time Reasoning Visualization */}
        {(strategyResults.length > 0 || isLoading) && (
          <div className="mb-8">
            <RealTimeReasoningViz
              strategies={strategyResults}
              isAnalyzing={isLoading}
              finalAnswer={finalAnswer}
            />
          </div>
        )}

        {/* Detailed Explanation */}
        {finalAnswer && (
          <ExplanationPanel answer={finalAnswer} />
        )}
      </div>
    </div>
  );
}
```

### Step 4.2: Analysis Hook

```typescript
// frontend/lib/hooks/useAnalysis.ts

import { useState } from 'react';
import { useAnalysisStore } from '@/lib/store/analysisStore';
import { useWebSocket } from './useWebSocket';
import { apiClient } from '@/lib/api/client';

export function useAnalysis() {
  const [isLoading, setIsLoading] = useState(false);
  const store = useAnalysisStore();

  const { sendMessage, isConnected } = useWebSocket(
    'ws://localhost:8080/ws/analyze',
    {
      onMessage: (message) => {
        if (message.type === 'STRATEGY_COMPLETE') {
          store.addStrategyResult(message.data);
        } else if (message.type === 'ENSEMBLE_DECISION') {
          store.setFinalAnswer(message.data);
        }
      },
    }
  );

  const analyze = async (question: any) => {
    try {
      setIsLoading(true);
      store.startAnalysis();
      store.setQuestion(question);

      const response = await apiClient.post<AnalysisResponse>(
        '/api/v1/analyze',
        { question }
      );

      // Results come through WebSocket in real-time
      // Final answer also set through WebSocket
      
    } catch (error) {
      console.error('Analysis failed:', error);
    } finally {
      setIsLoading(false);
    }
  };

  return {
    analyze,
    isLoading,
  };
}
```

---

## Phase 5: Testing & Integration (Week 8)

### Integration Tests

```java
// backend/api-gateway/src/test/java/com/calcipher/gateway/AnalysisIntegrationTest.java

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class AnalysisIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void testCompleteAnalysisFlow() {
        // Create test question
        Question question = Question.builder()
            .text("What is 2 + 2?")
            .options(List.of(
                QuestionOption.builder().label("A").text("3").build(),
                QuestionOption.builder().label("B").text("4").build(),
                QuestionOption.builder().label("C").text("5").build(),
                QuestionOption.builder().label("D").text("6").build()
            ))
            .build();

        AnalysisRequest request = AnalysisRequest.builder()
            .question(question)
            .build();

        // Send request
        ResponseEntity<AnalysisResponse> response = restTemplate.postForEntity(
            "/api/v1/analyze",
            request,
            AnalysisResponse.class
        );

        // Verify
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getAnswer()).isNotNull();
        assertThat(response.getBody().getStrategyBreakdown()).hasSize(7);
    }
}
```

---

## Phase 6: Deployment

### Production Docker Compose

```yaml
version: '3.8'

services:
  frontend:
    build: ./frontend
    ports:
      - "80:3000"
    environment:
      - NEXT_PUBLIC_API_URL=http://api-gateway:8080
    depends_on:
      - api-gateway

  api-gateway:
    build: ./backend/api-gateway
    ports:
      - "8080:8080"
    environment:
      - SPRING_PROFILES_ACTIVE=prod
    depends_on:
      - postgres
      - redis

  # All strategy services...
  bayesian-strategy:
    build: ./backend/strategy-engines/bayesian-reasoner
    ports:
      - "8081:8081"
    environment:
      - SERVER_PORT=8081

  # ... more services

volumes:
  postgres-data:
  redis-data:
```

---

## 🎯 Success Metrics

After implementation, you should achieve:

✅ **Technical**
- < 500ms total analysis time
- 99% uptime
- Handles 100+ concurrent users
- All 7 strategies executing in parallel

✅ **Functional**
- 60-70% baseline accuracy
- Explainable AI decisions
- Real-time visualization
- User personalization working

✅ **Portfolio Impact**
- Production-grade microservices
- Modern full-stack architecture
- Beautiful, unique UI
- Comprehensive testing

This is your complete implementation guide. Let's build the future of question analysis! 🚀

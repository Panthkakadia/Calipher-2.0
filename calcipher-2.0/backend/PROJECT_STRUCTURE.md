# Backend Project Structure - Spring Boot Microservices

## Directory Structure

```
backend/
├── api-gateway/                    # Main API Gateway
│   ├── src/main/java/com/calcipher/gateway/
│   │   ├── GatewayApplication.java
│   │   ├── config/
│   │   │   ├── SecurityConfig.java
│   │   │   ├── CorsConfig.java
│   │   │   └── WebSocketConfig.java
│   │   ├── controller/
│   │   │   ├── AnalysisController.java
│   │   │   ├── LearningController.java
│   │   │   └── AnalyticsController.java
│   │   ├── service/
│   │   │   ├── OrchestrationService.java
│   │   │   └── ResponseBuilderService.java
│   │   └── dto/
│   │       ├── QuestionRequest.java
│   │       ├── AnalysisResponse.java
│   │       └── FeedbackRequest.java
│   └── pom.xml
│
├── strategy-engines/               # Seven Strategy Microservices
│   ├── bayesian-reasoner/
│   │   ├── src/main/java/com/calcipher/strategy/bayesian/
│   │   │   ├── BayesianStrategyApplication.java
│   │   │   ├── engine/
│   │   │   │   ├── BayesianEngine.java
│   │   │   │   ├── PriorProbabilityCalculator.java
│   │   │   │   └── PosteriorUpdater.java
│   │   │   ├── model/
│   │   │   │   ├── BayesianPrediction.java
│   │   │   │   └── ProbabilityDistribution.java
│   │   │   └── controller/
│   │   │       └── BayesianController.java
│   │   └── pom.xml
│   │
│   ├── nlp-semantic-analyzer/
│   │   ├── src/main/java/com/calcipher/strategy/nlp/
│   │   │   ├── NLPStrategyApplication.java
│   │   │   ├── engine/
│   │   │   │   ├── SemanticAnalyzer.java
│   │   │   │   ├── SentenceTransformer.java
│   │   │   │   └── KeywordExtractor.java
│   │   │   ├── model/
│   │   │   │   ├── SemanticPrediction.java
│   │   │   │   └── SimilarityMatrix.java
│   │   │   └── controller/
│   │   │       └── NLPController.java
│   │   └── pom.xml
│   │
│   ├── game-theory-optimizer/
│   │   ├── src/main/java/com/calcipher/strategy/gametheory/
│   │   │   ├── GameTheoryApplication.java
│   │   │   ├── engine/
│   │   │   │   ├── NashEquilibriumSolver.java
│   │   │   │   ├── AdversarialModeler.java
│   │   │   │   └── StrategyOptimizer.java
│   │   │   └── model/
│   │   │       ├── GameMatrix.java
│   │   │       └── EquilibriumSolution.java
│   │   └── pom.xml
│   │
│   ├── psychometric-pattern/
│   │   ├── src/main/java/com/calcipher/strategy/psychometric/
│   │   │   ├── PsychometricApplication.java
│   │   │   ├── engine/
│   │   │   │   ├── DistractorAnalyzer.java
│   │   │   │   ├── PatternRecognizer.java
│   │   │   │   └── TestConstructionAnalyzer.java
│   │   │   └── model/
│   │   │       ├── DistractorPattern.java
│   │   │       └── PsychometricSignature.java
│   │   └── pom.xml
│   │
│   ├── structural-coherence/
│   │   ├── src/main/java/com/calcipher/strategy/structural/
│   │   │   ├── StructuralApplication.java
│   │   │   ├── engine/
│   │   │   │   ├── GrammarAnalyzer.java
│   │   │   │   ├── CoherenceScorer.java
│   │   │   │   └── OutlierDetector.java
│   │   │   └── model/
│   │   │       ├── StructuralScore.java
│   │   │       └── CoherenceMetrics.java
│   │   └── pom.xml
│   │
│   ├── knowledge-graph-reasoner/
│   │   ├── src/main/java/com/calcipher/strategy/knowledge/
│   │   │   ├── KnowledgeGraphApplication.java
│   │   │   ├── engine/
│   │   │   │   ├── GraphBuilder.java
│   │   │   │   ├── TransitiveReasoner.java
│   │   │   │   └── ConceptExtractor.java
│   │   │   └── model/
│   │   │       ├── ConceptGraph.java
│   │   │       └── RelationshipEdge.java
│   │   └── pom.xml
│   │
│   └── meta-learning-adaptive/
│       ├── src/main/java/com/calcipher/strategy/metalearning/
│       │   ├── MetaLearningApplication.java
│       │   ├── engine/
│       │   │   ├── AdaptiveEngine.java
│       │   │   ├── PerformanceTracker.java
│       │   │   └── WeightOptimizer.java
│       │   └── model/
│       │       ├── PerformanceHistory.java
│       │       └── AdaptiveWeights.java
│       └── pom.xml
│
├── ensemble-service/               # Ensemble Decision Maker
│   ├── src/main/java/com/calcipher/ensemble/
│   │   ├── EnsembleApplication.java
│   │   ├── engine/
│   │   │   ├── EnsembleDecisionMaker.java
│   │   │   ├── VotingAggregator.java
│   │   │   ├── ConfidenceCalibrator.java
│   │   │   └── ConsensusAnalyzer.java
│   │   ├── service/
│   │   │   ├── StrategyOrchestrator.java
│   │   │   └── ExplanationBuilder.java
│   │   └── model/
│   │       ├── EnrichedAnswer.java
│   │       ├── ConsensusMetrics.java
│   │       └── Explanation.java
│   └── pom.xml
│
├── learning-service/               # Adaptive Learning Engine
│   ├── src/main/java/com/calcipher/learning/
│   │   ├── LearningApplication.java
│   │   ├── service/
│   │   │   ├── AdaptiveLearningService.java
│   │   │   ├── UserProfileService.java
│   │   │   ├── PatternExtractionService.java
│   │   │   └── PerformanceAnalyticsService.java
│   │   ├── model/
│   │   │   ├── UserProfile.java
│   │   │   ├── LearnedPattern.java
│   │   │   └── PerformanceMetrics.java
│   │   ├── repository/
│   │   │   ├── UserProfileRepository.java
│   │   │   └── PatternRepository.java
│   │   └── kafka/
│   │       ├── FeedbackConsumer.java
│   │       └── LearningEventProducer.java
│   └── pom.xml
│
├── common/                         # Shared Libraries
│   ├── src/main/java/com/calcipher/common/
│   │   ├── model/
│   │   │   ├── Question.java
│   │   │   ├── QuestionOption.java
│   │   │   ├── QuestionContext.java
│   │   │   ├── StrategyPrediction.java
│   │   │   └── ConfidenceScore.java
│   │   ├── exception/
│   │   │   ├── CalcipherException.java
│   │   │   └── StrategyExecutionException.java
│   │   └── util/
│   │       ├── TextProcessor.java
│   │       └── StatisticalUtils.java
│   └── pom.xml
│
└── pom.xml                         # Parent POM
```

## Root POM Configuration (pom.xml)

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.2.0</version>
        <relativePath/>
    </parent>
    
    <groupId>com.calcipher</groupId>
    <artifactId>calcipher-parent</artifactId>
    <version>2.0.0</version>
    <packaging>pom</packaging>
    
    <name>Calcipher 2.0 - Parent</name>
    <description>Revolutionary Question Intelligence System</description>
    
    <modules>
        <module>common</module>
        <module>api-gateway</module>
        <module>strategy-engines/bayesian-reasoner</module>
        <module>strategy-engines/nlp-semantic-analyzer</module>
        <module>strategy-engines/game-theory-optimizer</module>
        <module>strategy-engines/psychometric-pattern</module>
        <module>strategy-engines/structural-coherence</module>
        <module>strategy-engines/knowledge-graph-reasoner</module>
        <module>strategy-engines/meta-learning-adaptive</module>
        <module>ensemble-service</module>
        <module>learning-service</module>
    </modules>
    
    <properties>
        <java.version>21</java.version>
        <spring-cloud.version>2023.0.0</spring-cloud.version>
        <lombok.version>1.18.30</lombok.version>
        <commons-math3.version>3.6.1</commons-math3.version>
        <opennlp.version>2.3.0</opennlp.version>
        <deeplearning4j.version>1.0.0-M2.1</deeplearning4j.version>
    </properties>
    
    <dependencyManagement>
        <dependencies>
            <!-- Spring Cloud -->
            <dependency>
                <groupId>org.springframework.cloud</groupId>
                <artifactId>spring-cloud-dependencies</artifactId>
                <version>${spring-cloud.version}</version>
                <type>pom</type>
                <scope>import</scope>
            </dependency>
            
            <!-- Internal Dependencies -->
            <dependency>
                <groupId>com.calcipher</groupId>
                <artifactId>common</artifactId>
                <version>${project.version}</version>
            </dependency>
            
            <!-- Apache Commons Math -->
            <dependency>
                <groupId>org.apache.commons</groupId>
                <artifactId>commons-math3</artifactId>
                <version>${commons-math3.version}</version>
            </dependency>
            
            <!-- NLP Libraries -->
            <dependency>
                <groupId>org.apache.opennlp</groupId>
                <artifactId>opennlp-tools</artifactId>
                <version>${opennlp.version}</version>
            </dependency>
            
            <!-- Deep Learning -->
            <dependency>
                <groupId>org.deeplearning4j</groupId>
                <artifactId>deeplearning4j-nlp</artifactId>
                <version>${deeplearning4j.version}</version>
            </dependency>
        </dependencies>
    </dependencyManagement>
    
    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
                <configuration>
                    <excludes>
                        <exclude>
                            <groupId>org.projectlombok</groupId>
                            <artifactId>lombok</artifactId>
                        </exclude>
                    </excludes>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

## API Gateway POM (api-gateway/pom.xml)

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    
    <parent>
        <groupId>com.calcipher</groupId>
        <artifactId>calcipher-parent</artifactId>
        <version>2.0.0</version>
        <relativePath>../pom.xml</relativePath>
    </parent>
    
    <artifactId>api-gateway</artifactId>
    <name>Calcipher - API Gateway</name>
    
    <dependencies>
        <!-- Spring Boot Starters -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-webflux</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-websocket</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-redis</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-actuator</artifactId>
        </dependency>
        
        <!-- PostgreSQL -->
        <dependency>
            <groupId>org.postgresql</groupId>
            <artifactId>postgresql</artifactId>
            <scope>runtime</scope>
        </dependency>
        
        <!-- Redis -->
        <dependency>
            <groupId>redis.clients</groupId>
            <artifactId>jedis</artifactId>
        </dependency>
        
        <!-- Monitoring -->
        <dependency>
            <groupId>io.micrometer</groupId>
            <artifactId>micrometer-registry-prometheus</artifactId>
        </dependency>
        
        <!-- Lombok -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <optional>true</optional>
        </dependency>
        
        <!-- Internal Common Library -->
        <dependency>
            <groupId>com.calcipher</groupId>
            <artifactId>common</artifactId>
        </dependency>
        
        <!-- Testing -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
    </dependencies>
</project>
```

## Strategy Engine Example POM (bayesian-reasoner/pom.xml)

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    
    <parent>
        <groupId>com.calcipher</groupId>
        <artifactId>calcipher-parent</artifactId>
        <version>2.0.0</version>
        <relativePath>../../pom.xml</relativePath>
    </parent>
    
    <artifactId>bayesian-reasoner</artifactId>
    <name>Calcipher - Bayesian Strategy</name>
    
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        
        <!-- Apache Commons Math for statistical calculations -->
        <dependency>
            <groupId>org.apache.commons</groupId>
            <artifactId>commons-math3</artifactId>
        </dependency>
        
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <optional>true</optional>
        </dependency>
        
        <dependency>
            <groupId>com.calcipher</groupId>
            <artifactId>common</artifactId>
        </dependency>
        
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
    </dependencies>
</project>
```

## Quick Start Script (setup.sh)

```bash
#!/bin/bash

echo "🚀 Setting up Calcipher 2.0 Backend..."

# Create all directories
echo "Creating directory structure..."
mkdir -p backend/{api-gateway,ensemble-service,learning-service,common}/src/main/{java,resources}
mkdir -p backend/strategy-engines/{bayesian-reasoner,nlp-semantic-analyzer,game-theory-optimizer,psychometric-pattern,structural-coherence,knowledge-graph-reasoner,meta-learning-adaptive}/src/main/{java,resources}

# Copy POM files
echo "Setting up Maven configuration..."
# (POMs would be created here)

# Build all modules
echo "Building all modules..."
cd backend
mvn clean install -DskipTests

echo "✅ Backend setup complete!"
echo "Next steps:"
echo "1. Configure application.yml for each service"
echo "2. Implement core business logic"
echo "3. Run docker-compose up for dependencies"
echo "4. Start services individually for development"
```

## Application Configuration Template

```yaml
# application.yml (for each service)
spring:
  application:
    name: ${SERVICE_NAME}
  
  datasource:
    url: jdbc:postgresql://localhost:5432/calcipher
    username: postgres
    password: ${DB_PASSWORD}
    driver-class-name: org.postgresql.Driver
  
  jpa:
    hibernate:
      ddl-auto: validate
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
        format_sql: true
    show-sql: false
  
  redis:
    host: localhost
    port: 6379
    password: ${REDIS_PASSWORD}
  
  kafka:
    bootstrap-servers: localhost:9092
    consumer:
      group-id: ${SERVICE_NAME}-group
    producer:
      key-serializer: org.apache.kafka.common.serialization.StringSerializer
      value-serializer: org.springframework.kafka.support.serializer.JsonSerializer

server:
  port: ${SERVER_PORT:8080}

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,prometheus
  metrics:
    export:
      prometheus:
        enabled: true

logging:
  level:
    com.calcipher: DEBUG
    org.springframework: INFO
```

This structure sets up a complete microservices architecture ready for implementation!

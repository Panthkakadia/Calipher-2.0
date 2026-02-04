package com.calcipher.common.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import java.util.Map;

/**
 * Core Question model representing an MCQ with context
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Question {
    private String id;
    private String text;
    private List<QuestionOption> options;
    private QuestionContext context;
    private Map<String, Object> metadata;
}

/**
 * Individual answer option
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionOption {
    private String label;        // A, B, C, D
    private String text;
    private Map<String, Object> metadata;
}

/**
 * Context about the question (subject, difficulty, type)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionContext {
    private String subject;
    private String difficulty;   // easy, medium, hard
    private String questionType; // factual, analytical, conceptual, etc.
    private String domain;       // SAT, GMAT, Medical, Programming, etc.
    private Map<String, Object> additionalContext;
}

/**
 * Prediction from a single strategy
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StrategyPrediction {
    private String strategyName;
    private String predictedOption;
    private ConfidenceScore confidence;
    private StrategyReasoning reasoning;
    private long executionTimeMs;
}

/**
 * Confidence score with detailed breakdown
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConfidenceScore {
    private double overall;      // 0.0 to 1.0
    private Map<String, Double> perOption; // Confidence for each option
    private String confidenceLevel; // LOW, MEDIUM, HIGH
    private List<String> uncertaintyFactors;
}

/**
 * Detailed reasoning from a strategy
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StrategyReasoning {
    private String summary;
    private List<String> keyFactors;
    private Map<String, Object> detailedAnalysis;
    private List<String> supportingEvidence;
    private List<String> contraIndicators;
}

/**
 * Enriched final answer with ensemble decision
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EnrichedAnswer {
    private String selectedOption;
    private ConfidenceScore confidence;
    private Explanation explanation;
    private ConsensusMetrics consensus;
    private Map<String, StrategyPrediction> strategyBreakdown;
    private Map<String, Object> metadata;
}

/**
 * Consensus metrics across strategies
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConsensusMetrics {
    private double consensusLevel;  // 0.0 to 1.0
    private int agreementCount;
    private int disagreementCount;
    private String consensusType;   // STRONG, MODERATE, WEAK, DIVIDED
    private Map<String, Integer> votingDistribution;
}

/**
 * Human-readable explanation
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Explanation {
    private String summary;
    private List<String> mainReasons;
    private Map<String, String> optionAnalysis; // Why each option was/wasn't chosen
    private List<String> keyInsights;
    private String confidenceRationale;
}

/**
 * User profile for personalization
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserProfile {
    private String userId;
    private Map<String, SubjectPerformance> subjectPerformance;
    private Map<String, Double> strategyWeights;
    private KnowledgeGraph knowledgeGraph;
    private PerformanceStats overallStats;
    private Map<String, Object> preferences;
}

/**
 * Performance in a specific subject
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubjectPerformance {
    private String subject;
    private double accuracy;
    private int totalQuestions;
    private int correctAnswers;
    private double averageConfidence;
    private List<String> strongConcepts;
    private List<String> weakConcepts;
}

/**
 * Knowledge graph of mastered concepts
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeGraph {
    private Map<String, ConceptNode> concepts;
    private List<ConceptRelationship> relationships;
}

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConceptNode {
    private String conceptId;
    private String name;
    private double masteryLevel;
    private int exposureCount;
}

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConceptRelationship {
    private String fromConcept;
    private String toConcept;
    private String relationType;
    private double strength;
}

/**
 * Overall performance statistics
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PerformanceStats {
    private int totalQuestions;
    private double overallAccuracy;
    private double averageConfidence;
    private int currentStreak;
    private int bestStreak;
    private Map<String, Integer> difficultyBreakdown;
}

/**
 * Learned pattern from historical data
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LearnedPattern {
    private String patternId;
    private String patternType;
    private Map<String, Object> signature;
    private double successRate;
    private int occurrenceCount;
    private List<String> contexts;
}

/**
 * Request DTO for analysis
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalysisRequest {
    private Question question;
    private String userId;  // Optional, for personalization
    private Map<String, Boolean> strategyPreferences; // Which strategies to use
    private boolean enableLearning;
}

/**
 * Response DTO for analysis
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalysisResponse {
    private EnrichedAnswer answer;
    private Map<String, StrategyPrediction> strategyBreakdown;
    private ConsensusMetrics consensus;
    private ProcessingMetadata metadata;
}

/**
 * Processing metadata
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProcessingMetadata {
    private long totalProcessingTimeMs;
    private int strategiesExecuted;
    private String processingId;
    private long timestamp;
    private Map<String, Object> debugInfo;
}

/**
 * Feedback request for learning
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackRequest {
    private String questionId;
    private String correctAnswer;
    private String userAnswer;
    private String userId;
    private long timeTakenSeconds;
    private Map<String, Object> additionalContext;
}

/**
 * Learning update response
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LearningUpdateResponse {
    private double accuracyImprovement;
    private boolean strategyWeightsUpdated;
    private int newPatternsLearned;
    private UserStats updatedUserStats;
}

/**
 * User statistics
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserStats {
    private int totalQuestions;
    private double accuracy;
    private List<String> strongSubjects;
    private List<String> improvementAreas;
    private Map<String, Double> subjectAccuracy;
}

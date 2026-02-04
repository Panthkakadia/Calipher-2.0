package com.calcipher.strategy.bayesian;

import com.calcipher.common.model.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.math3.distribution.BetaDistribution;
import org.apache.commons.math3.stat.inference.ChiSquareTest;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Bayesian Probabilistic Reasoner Strategy
 * 
 * This strategy uses Bayesian inference to calculate the probability
 * that each answer option is correct based on:
 * 1. Prior probabilities (based on test design patterns)
 * 2. Likelihood (based on question characteristics)
 * 3. Evidence (from question and option analysis)
 * 
 * Unique Angle: Statistical likelihood based on test design patterns
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BayesianEngine {

    private final PriorProbabilityCalculator priorCalculator;
    private final LikelihoodEstimator likelihoodEstimator;
    private final EvidenceAnalyzer evidenceAnalyzer;
    
    /**
     * Main prediction method using Bayesian reasoning
     */
    public StrategyPrediction predict(Question question) {
        long startTime = System.currentTimeMillis();
        
        try {
            log.info("Starting Bayesian analysis for question: {}", question.getId());
            
            // Step 1: Calculate prior probabilities for each option
            Map<String, Double> priors = priorCalculator.calculatePriors(question);
            log.debug("Prior probabilities: {}", priors);
            
            // Step 2: Gather evidence from question analysis
            Evidence evidence = evidenceAnalyzer.analyzeQuestion(question);
            log.debug("Evidence collected: {}", evidence);
            
            // Step 3: Calculate likelihood of evidence given each option
            Map<String, Double> likelihoods = likelihoodEstimator.estimateLikelihoods(
                question, evidence
            );
            log.debug("Likelihoods: {}", likelihoods);
            
            // Step 4: Apply Bayes' Theorem to get posterior probabilities
            Map<String, Double> posteriors = calculatePosteriors(priors, likelihoods);
            log.debug("Posterior probabilities: {}", posteriors);
            
            // Step 5: Select best option and build prediction
            String bestOption = selectBestOption(posteriors);
            ConfidenceScore confidence = buildConfidenceScore(posteriors, evidence);
            StrategyReasoning reasoning = buildReasoning(
                priors, likelihoods, posteriors, evidence, bestOption
            );
            
            long executionTime = System.currentTimeMillis() - startTime;
            
            return StrategyPrediction.builder()
                .strategyName("BayesianReasoner")
                .predictedOption(bestOption)
                .confidence(confidence)
                .reasoning(reasoning)
                .executionTimeMs(executionTime)
                .build();
                
        } catch (Exception e) {
            log.error("Error in Bayesian prediction", e);
            throw new StrategyExecutionException("Bayesian prediction failed", e);
        }
    }
    
    /**
     * Calculate posterior probabilities using Bayes' Theorem:
     * P(Option|Evidence) = P(Evidence|Option) * P(Option) / P(Evidence)
     */
    private Map<String, Double> calculatePosteriors(
        Map<String, Double> priors,
        Map<String, Double> likelihoods
    ) {
        // Calculate P(Evidence) = sum of P(Evidence|Option) * P(Option) for all options
        double pEvidence = priors.entrySet().stream()
            .mapToDouble(entry -> {
                String option = entry.getKey();
                return likelihoods.get(option) * entry.getValue();
            })
            .sum();
        
        // Calculate posterior for each option
        Map<String, Double> posteriors = new HashMap<>();
        for (String option : priors.keySet()) {
            double posterior = (likelihoods.get(option) * priors.get(option)) / pEvidence;
            posteriors.put(option, posterior);
        }
        
        return posteriors;
    }
    
    /**
     * Select the option with highest posterior probability
     */
    private String selectBestOption(Map<String, Double> posteriors) {
        return posteriors.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElseThrow(() -> new IllegalStateException("No best option found"));
    }
    
    /**
     * Build confidence score with uncertainty analysis
     */
    private ConfidenceScore buildConfidenceScore(
        Map<String, Double> posteriors,
        Evidence evidence
    ) {
        double maxPosterior = Collections.max(posteriors.values());
        
        // Calculate entropy to measure uncertainty
        double entropy = calculateEntropy(posteriors);
        double normalizedEntropy = entropy / Math.log(posteriors.size());
        
        // Confidence is inversely related to entropy
        double overallConfidence = maxPosterior * (1 - normalizedEntropy);
        
        // Determine confidence level
        String confidenceLevel;
        if (overallConfidence > 0.8) {
            confidenceLevel = "HIGH";
        } else if (overallConfidence > 0.5) {
            confidenceLevel = "MEDIUM";
        } else {
            confidenceLevel = "LOW";
        }
        
        // Identify uncertainty factors
        List<String> uncertaintyFactors = new ArrayList<>();
        if (normalizedEntropy > 0.7) {
            uncertaintyFactors.add("High entropy across options");
        }
        if (evidence.getConflictingSignals() > 0) {
            uncertaintyFactors.add("Conflicting evidence detected");
        }
        if (maxPosterior < 0.4) {
            uncertaintyFactors.add("No clearly dominant option");
        }
        
        return ConfidenceScore.builder()
            .overall(overallConfidence)
            .perOption(posteriors)
            .confidenceLevel(confidenceLevel)
            .uncertaintyFactors(uncertaintyFactors)
            .build();
    }
    
    /**
     * Calculate Shannon entropy of probability distribution
     */
    private double calculateEntropy(Map<String, Double> probabilities) {
        return probabilities.values().stream()
            .filter(p -> p > 0)
            .mapToDouble(p -> -p * Math.log(p))
            .sum();
    }
    
    /**
     * Build detailed reasoning explanation
     */
    private StrategyReasoning buildReasoning(
        Map<String, Double> priors,
        Map<String, Double> likelihoods,
        Map<String, Double> posteriors,
        Evidence evidence,
        String bestOption
    ) {
        List<String> keyFactors = new ArrayList<>();
        
        // Explain why this option was chosen
        double bestPosterior = posteriors.get(bestOption);
        double bestPrior = priors.get(bestOption);
        double bestLikelihood = likelihoods.get(bestOption);
        
        keyFactors.add(String.format(
            "Posterior probability: %.2f%%", bestPosterior * 100
        ));
        
        if (bestPrior > 0.3) {
            keyFactors.add(String.format(
                "Strong prior probability (%.2f%%) based on answer distribution patterns",
                bestPrior * 100
            ));
        }
        
        if (bestLikelihood > 0.7) {
            keyFactors.add(String.format(
                "High likelihood (%.2f%%) given question evidence",
                bestLikelihood * 100
            ));
        }
        
        // Compare to other options
        List<String> comparisons = posteriors.entrySet().stream()
            .filter(e -> !e.getKey().equals(bestOption))
            .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
            .limit(2)
            .map(e -> String.format(
                "Option %s: %.2f%% probability",
                e.getKey(), e.getValue() * 100
            ))
            .collect(Collectors.toList());
        
        Map<String, Object> detailedAnalysis = new HashMap<>();
        detailedAnalysis.put("priors", priors);
        detailedAnalysis.put("likelihoods", likelihoods);
        detailedAnalysis.put("posteriors", posteriors);
        detailedAnalysis.put("entropy", calculateEntropy(posteriors));
        detailedAnalysis.put("evidence_summary", evidence);
        
        return StrategyReasoning.builder()
            .summary(String.format(
                "Bayesian analysis indicates Option %s with %.2f%% probability",
                bestOption, bestPosterior * 100
            ))
            .keyFactors(keyFactors)
            .detailedAnalysis(detailedAnalysis)
            .supportingEvidence(evidence.getPositiveSignals())
            .contraIndicators(comparisons)
            .build();
    }
}

/**
 * Calculates prior probabilities based on test design patterns
 */
@Service
@Slf4j
class PriorProbabilityCalculator {
    
    public Map<String, Double> calculatePriors(Question question) {
        int numOptions = question.getOptions().size();
        Map<String, Double> priors = new HashMap<>();
        
        // Base uniform prior
        double uniformPrior = 1.0 / numOptions;
        
        for (QuestionOption option : question.getOptions()) {
            double prior = uniformPrior;
            
            // Adjust based on known test design patterns
            prior = adjustForAnswerDistribution(prior, option, question);
            prior = adjustForOptionLength(prior, option, question);
            prior = adjustForSpecialOptions(prior, option);
            
            priors.put(option.getLabel(), prior);
        }
        
        // Normalize to ensure sum = 1
        return normalizeProbabilities(priors);
    }
    
    /**
     * Test makers often avoid clustering correct answers
     * Adjust based on historical answer distribution patterns
     */
    private double adjustForAnswerDistribution(
        double prior,
        QuestionOption option,
        Question question
    ) {
        // In real implementation, this would use historical data
        // For now, slight preference for middle options
        String label = option.getLabel();
        int totalOptions = question.getOptions().size();
        
        if (totalOptions == 4) {
            // B and C are statistically more common in 4-option MCQs
            if (label.equals("B") || label.equals("C")) {
                return prior * 1.1;
            }
        }
        
        return prior;
    }
    
    /**
     * Longer options are sometimes more likely to be correct
     * (test makers add qualifiers to make answer precise)
     */
    private double adjustForOptionLength(
        double prior,
        QuestionOption option,
        Question question
    ) {
        List<Integer> lengths = question.getOptions().stream()
            .map(opt -> opt.getText().length())
            .sorted()
            .collect(Collectors.toList());
        
        int medianLength = lengths.get(lengths.size() / 2);
        int optionLength = option.getText().length();
        
        // Moderate boost for longer options
        if (optionLength > medianLength * 1.3) {
            return prior * 1.05;
        }
        
        return prior;
    }
    
    /**
     * Adjust for special options like "All of the above" or "None of the above"
     */
    private double adjustForSpecialOptions(double prior, QuestionOption option) {
        String text = option.getText().toLowerCase();
        
        // "All of the above" is often correct when present
        if (text.contains("all of the above") || text.contains("all of these")) {
            return prior * 1.2;
        }
        
        // "None of the above" is less commonly correct
        if (text.contains("none of the above") || text.contains("none of these")) {
            return prior * 0.8;
        }
        
        return prior;
    }
    
    private Map<String, Double> normalizeProbabilities(Map<String, Double> probs) {
        double sum = probs.values().stream().mapToDouble(Double::doubleValue).sum();
        Map<String, Double> normalized = new HashMap<>();
        
        for (Map.Entry<String, Double> entry : probs.entrySet()) {
            normalized.put(entry.getKey(), entry.getValue() / sum);
        }
        
        return normalized;
    }
}

/**
 * Analyzes the question to gather evidence
 */
@Service
@Slf4j
class EvidenceAnalyzer {
    
    public Evidence analyzeQuestion(Question question) {
        Evidence evidence = new Evidence();
        
        // Analyze question stem for clues
        analyzeQuestionStem(question.getText(), evidence);
        
        // Analyze relationships between options
        analyzeOptionRelationships(question.getOptions(), evidence);
        
        // Analyze grammatical structure
        analyzeGrammar(question, evidence);
        
        return evidence;
    }
    
    private void analyzeQuestionStem(String questionText, Evidence evidence) {
        // Detect absolute words (usually indicators of wrong answers)
        if (containsAbsoluteWords(questionText)) {
            evidence.addSignal("Question contains absolute language");
        }
        
        // Detect qualification words (often in correct answers)
        if (containsQualifiers(questionText)) {
            evidence.addSignal("Question contains qualifiers");
        }
    }
    
    private void analyzeOptionRelationships(List<QuestionOption> options, Evidence evidence) {
        // Check if options are mutually exclusive
        // Check if some options are subsets of others
        // This would be more sophisticated in real implementation
        
        for (int i = 0; i < options.size(); i++) {
            for (int j = i + 1; j < options.size(); j++) {
                String opt1 = options.get(i).getText().toLowerCase();
                String opt2 = options.get(j).getText().toLowerCase();
                
                // If one option contains another, there's a relationship
                if (opt1.contains(opt2) || opt2.contains(opt1)) {
                    evidence.addSignal("Options have subset relationship");
                }
            }
        }
    }
    
    private void analyzeGrammar(Question question, Evidence evidence) {
        // Check subject-verb agreement
        // Check for grammatical consistency
        // More sophisticated NLP would be used in practice
        
        for (QuestionOption option : question.getOptions()) {
            if (hasGrammaticalIssues(question.getText(), option.getText())) {
                evidence.addNegativeSignal(
                    "Option " + option.getLabel() + " has grammatical inconsistency"
                );
            }
        }
    }
    
    private boolean containsAbsoluteWords(String text) {
        String[] absoluteWords = {"always", "never", "all", "none", "every", "only"};
        String lowerText = text.toLowerCase();
        return Arrays.stream(absoluteWords).anyMatch(lowerText::contains);
    }
    
    private boolean containsQualifiers(String text) {
        String[] qualifiers = {"usually", "often", "sometimes", "may", "might", "can"};
        String lowerText = text.toLowerCase();
        return Arrays.stream(qualifiers).anyMatch(lowerText::contains);
    }
    
    private boolean hasGrammaticalIssues(String question, String option) {
        // Simplified check - real implementation would use NLP
        // Check if question ends with "a" but option starts with vowel, etc.
        return false; // Placeholder
    }
}

/**
 * Estimates likelihood of evidence given each option
 */
@Service
@Slf4j
class LikelihoodEstimator {
    
    public Map<String, Double> estimateLikelihoods(Question question, Evidence evidence) {
        Map<String, Double> likelihoods = new HashMap<>();
        
        for (QuestionOption option : question.getOptions()) {
            double likelihood = calculateLikelihoodForOption(option, evidence, question);
            likelihoods.put(option.getLabel(), likelihood);
        }
        
        return likelihoods;
    }
    
    private double calculateLikelihoodForOption(
        QuestionOption option,
        Evidence evidence,
        Question question
    ) {
        double baseLikelihood = 0.5; // Neutral starting point
        
        // Adjust based on positive signals matching this option
        for (String signal : evidence.getPositiveSignals()) {
            if (signalAppliesTo option(signal, option)) {
                baseLikelihood *= 1.2;
            }
        }
        
        // Adjust based on negative signals
        for (String signal : evidence.getNegativeSignals()) {
            if (signalAppliesToOption(signal, option)) {
                baseLikelihood *= 0.8;
            }
        }
        
        // Ensure likelihood stays in valid range
        return Math.max(0.01, Math.min(0.99, baseLikelihood));
    }
    
    private boolean signalAppliesToOption(String signal, QuestionOption option) {
        // Check if signal mentions this specific option
        return signal.contains("Option " + option.getLabel());
    }
}

/**
 * Evidence collected from question analysis
 */
@lombok.Data
class Evidence {
    private List<String> positiveSignals = new ArrayList<>();
    private List<String> negativeSignals = new ArrayList<>();
    private int conflictingSignals = 0;
    
    public void addSignal(String signal) {
        positiveSignals.add(signal);
    }
    
    public void addNegativeSignal(String signal) {
        negativeSignals.add(signal);
    }
    
    public void markConflict() {
        conflictingSignals++;
    }
}

/**
 * Custom exception for strategy execution errors
 */
class StrategyExecutionException extends RuntimeException {
    public StrategyExecutionException(String message, Throwable cause) {
        super(message, cause);
    }
}

import React, { useEffect, useState } from 'react';
import { motion, AnimatePresence } from 'framer-motion';
import { Brain, Zap, TrendingUp, Target, Network, Lightbulb, Sparkles } from 'lucide-react';

// Strategy icons and colors
const STRATEGY_CONFIG = {
  BayesianReasoner: {
    icon: TrendingUp,
    color: '#06b6d4', // cyan
    gradient: 'from-cyan-500 to-blue-600',
    name: 'Bayesian Probabilistic',
  },
  SemanticAnalyzer: {
    icon: Brain,
    color: '#8b5cf6', // purple
    gradient: 'from-purple-500 to-pink-600',
    name: 'NLP Semantic',
  },
  GameTheoryOptimizer: {
    icon: Target,
    color: '#f59e0b', // amber
    gradient: 'from-amber-500 to-orange-600',
    name: 'Game Theory',
  },
  PsychometricPattern: {
    icon: Sparkles,
    color: '#ec4899', // pink
    gradient: 'from-pink-500 to-rose-600',
    name: 'Psychometric',
  },
  StructuralCoherence: {
    icon: Network,
    color: '#10b981', // emerald
    gradient: 'from-emerald-500 to-teal-600',
    name: 'Structural',
  },
  KnowledgeGraphReasoner: {
    icon: Lightbulb,
    color: '#f97316', // orange
    gradient: 'from-orange-500 to-red-600',
    name: 'Knowledge Graph',
  },
  MetaLearningAdaptive: {
    icon: Zap,
    color: '#6366f1', // indigo
    gradient: 'from-indigo-500 to-purple-600',
    name: 'Meta-Learning',
  },
};

interface StrategyResult {
  strategyName: keyof typeof STRATEGY_CONFIG;
  predictedOption: string;
  confidence: number;
  reasoning: string;
  status: 'pending' | 'analyzing' | 'complete';
}

interface RealTimeReasoningVizProps {
  strategies: StrategyResult[];
  isAnalyzing: boolean;
  finalAnswer?: {
    selectedOption: string;
    confidence: number;
  };
}

export function RealTimeReasoningViz({
  strategies,
  isAnalyzing,
  finalAnswer,
}: RealTimeReasoningVizProps) {
  const [pulseIndex, setPulseIndex] = useState(0);

  // Animated pulse effect through strategies
  useEffect(() => {
    if (!isAnalyzing) return;
    
    const interval = setInterval(() => {
      setPulseIndex((prev) => (prev + 1) % 7);
    }, 800);
    
    return () => clearInterval(interval);
  }, [isAnalyzing]);

  return (
    <div className="relative w-full max-w-6xl mx-auto">
      {/* Ambient background glow */}
      <div className="absolute inset-0 bg-gradient-to-br from-indigo-900/20 via-purple-900/20 to-pink-900/20 blur-3xl -z-10" />
      
      {/* Main container with glass morphism */}
      <div className="relative bg-gradient-to-br from-slate-900/80 to-slate-800/80 backdrop-blur-xl rounded-3xl border border-slate-700/50 shadow-2xl overflow-hidden">
        
        {/* Header with animated gradient */}
        <div className="relative px-8 py-6 border-b border-slate-700/50 overflow-hidden">
          <div className="absolute inset-0 bg-gradient-to-r from-cyan-500/10 via-purple-500/10 to-pink-500/10 animate-pulse-slow" />
          
          <div className="relative flex items-center justify-between">
            <div>
              <h2 className="text-3xl font-bold bg-gradient-to-r from-cyan-400 via-purple-400 to-pink-400 bg-clip-text text-transparent">
                Neural Strategy Ensemble
              </h2>
              <p className="text-slate-400 mt-1 font-light">
                7 AI Reasoning Engines Working in Parallel
              </p>
            </div>
            
            {isAnalyzing && (
              <div className="flex items-center space-x-3">
                <div className="relative">
                  <div className="w-3 h-3 bg-cyan-500 rounded-full animate-ping absolute" />
                  <div className="w-3 h-3 bg-cyan-500 rounded-full" />
                </div>
                <span className="text-cyan-400 font-medium animate-pulse">
                  Analyzing...
                </span>
              </div>
            )}
          </div>
        </div>

        {/* Strategy visualization grid */}
        <div className="p-8">
          <div className="space-y-4">
            {Object.entries(STRATEGY_CONFIG).map(([key, config], index) => {
              const strategyKey = key as keyof typeof STRATEGY_CONFIG;
              const result = strategies.find(s => s.strategyName === strategyKey);
              const Icon = config.icon;
              const isActive = result?.status === 'analyzing' || pulseIndex === index;
              const isComplete = result?.status === 'complete';

              return (
                <motion.div
                  key={key}
                  initial={{ opacity: 0, x: -50 }}
                  animate={{ opacity: 1, x: 0 }}
                  transition={{ delay: index * 0.1 }}
                  className="relative"
                >
                  {/* Strategy card */}
                  <div className={`
                    relative group rounded-2xl overflow-hidden transition-all duration-500
                    ${isActive ? 'scale-[1.02] shadow-lg' : 'hover:scale-[1.01]'}
                    ${isComplete ? 'bg-gradient-to-r ' + config.gradient + ' p-[2px]' : 'bg-slate-800/50 border border-slate-700/50'}
                  `}>
                    <div className="bg-slate-900/90 rounded-2xl p-5">
                      <div className="flex items-center justify-between">
                        {/* Left: Strategy info */}
                        <div className="flex items-center space-x-4 flex-1">
                          {/* Icon with animated glow */}
                          <div className="relative">
                            <div
                              className={`
                                absolute inset-0 rounded-xl blur-xl transition-opacity duration-500
                                ${isActive ? 'opacity-75' : 'opacity-0'}
                              `}
                              style={{ backgroundColor: config.color }}
                            />
                            <div
                              className={`
                                relative w-12 h-12 rounded-xl flex items-center justify-center
                                transition-all duration-500
                                ${isComplete ? 'bg-gradient-to-br ' + config.gradient : 'bg-slate-800'}
                              `}
                            >
                              <Icon
                                className={`
                                  w-6 h-6 transition-all duration-500
                                  ${isActive ? 'animate-spin-slow' : ''}
                                  ${isComplete ? 'text-white' : 'text-slate-400'}
                                `}
                              />
                            </div>
                          </div>

                          {/* Strategy name and status */}
                          <div className="flex-1">
                            <h3 className="text-lg font-semibold text-white">
                              {config.name}
                            </h3>
                            <p className="text-sm text-slate-400 mt-0.5">
                              {result?.status === 'analyzing' && 'Computing probabilities...'}
                              {result?.status === 'complete' && `Predicts: Option ${result.predictedOption}`}
                              {result?.status === 'pending' && 'Waiting to execute'}
                              {!result && 'Ready'}
                            </p>
                          </div>
                        </div>

                        {/* Right: Confidence visualization */}
                        {result && (
                          <div className="flex items-center space-x-4">
                            {/* Confidence bar */}
                            <div className="w-48 h-3 bg-slate-800 rounded-full overflow-hidden">
                              <motion.div
                                initial={{ width: 0 }}
                                animate={{ width: `${result.confidence * 100}%` }}
                                transition={{ duration: 1, ease: 'easeOut' }}
                                className={`h-full bg-gradient-to-r ${config.gradient} rounded-full relative`}
                              >
                                {/* Shimmer effect */}
                                <div className="absolute inset-0 bg-gradient-to-r from-transparent via-white/20 to-transparent animate-pulse" />
                              </motion.div>
                            </div>

                            {/* Confidence percentage */}
                            <motion.div
                              initial={{ scale: 0 }}
                              animate={{ scale: 1 }}
                              transition={{ delay: 0.5, type: 'spring' }}
                              className="text-right min-w-[60px]"
                            >
                              <div className="text-2xl font-bold text-white">
                                {Math.round(result.confidence * 100)}%
                              </div>
                              <div className="text-xs text-slate-400 uppercase tracking-wider">
                                Confidence
                              </div>
                            </motion.div>
                          </div>
                        )}
                      </div>

                      {/* Expandable reasoning (when complete) */}
                      <AnimatePresence>
                        {isComplete && result && (
                          <motion.div
                            initial={{ height: 0, opacity: 0 }}
                            animate={{ height: 'auto', opacity: 1 }}
                            exit={{ height: 0, opacity: 0 }}
                            transition={{ duration: 0.3 }}
                            className="mt-4 pt-4 border-t border-slate-700/50"
                          >
                            <p className="text-sm text-slate-300 leading-relaxed">
                              {result.reasoning}
                            </p>
                          </motion.div>
                        )}
                      </AnimatePresence>
                    </div>
                  </div>

                  {/* Connection lines between strategies (when analyzing) */}
                  {isActive && index < 6 && (
                    <motion.div
                      initial={{ scaleY: 0 }}
                      animate={{ scaleY: 1 }}
                      className="absolute left-6 top-full w-0.5 h-4 bg-gradient-to-b from-cyan-500 to-transparent"
                    />
                  )}
                </motion.div>
              );
            })}
          </div>

          {/* Final decision panel */}
          <AnimatePresence>
            {finalAnswer && (
              <motion.div
                initial={{ opacity: 0, y: 50, scale: 0.9 }}
                animate={{ opacity: 1, y: 0, scale: 1 }}
                transition={{ delay: 0.3, type: 'spring', stiffness: 200 }}
                className="mt-8 relative"
              >
                {/* Dramatic glow effect */}
                <div className="absolute inset-0 bg-gradient-to-r from-cyan-500/30 via-purple-500/30 to-pink-500/30 blur-2xl animate-pulse-slow -z-10" />
                
                <div className="relative bg-gradient-to-br from-slate-900 to-slate-800 rounded-3xl p-8 border-2 border-cyan-500/50 shadow-2xl">
                  <div className="flex items-center justify-between">
                    <div>
                      <div className="flex items-center space-x-3 mb-3">
                        <Sparkles className="w-8 h-8 text-yellow-400 animate-pulse" />
                        <h3 className="text-2xl font-bold bg-gradient-to-r from-cyan-400 to-purple-400 bg-clip-text text-transparent">
                          Ensemble Decision
                        </h3>
                      </div>
                      <p className="text-slate-400 text-lg">
                        Final answer selected through multi-strategy consensus
                      </p>
                    </div>

                    {/* Final answer display */}
                    <div className="text-right">
                      <motion.div
                        initial={{ scale: 0, rotate: -180 }}
                        animate={{ scale: 1, rotate: 0 }}
                        transition={{ type: 'spring', stiffness: 200, delay: 0.5 }}
                        className="inline-flex items-center justify-center w-24 h-24 rounded-2xl bg-gradient-to-br from-cyan-500 to-purple-600 shadow-lg shadow-cyan-500/50"
                      >
                        <span className="text-5xl font-black text-white">
                          {finalAnswer.selectedOption}
                        </span>
                      </motion.div>
                      <div className="mt-3">
                        <div className="text-3xl font-bold text-white">
                          {Math.round(finalAnswer.confidence * 100)}%
                        </div>
                        <div className="text-sm text-slate-400 uppercase tracking-wider">
                          Final Confidence
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
              </motion.div>
            )}
          </AnimatePresence>
        </div>
      </div>

      {/* Decorative particles */}
      {isAnalyzing && (
        <div className="absolute inset-0 pointer-events-none">
          {[...Array(20)].map((_, i) => (
            <motion.div
              key={i}
              initial={{
                x: Math.random() * 100 + '%',
                y: Math.random() * 100 + '%',
                scale: 0,
              }}
              animate={{
                y: [null, `${Math.random() * -20}%`],
                scale: [0, 1, 0],
                opacity: [0, 1, 0],
              }}
              transition={{
                duration: 2 + Math.random() * 2,
                repeat: Infinity,
                delay: Math.random() * 2,
              }}
              className="absolute w-1 h-1 bg-cyan-400 rounded-full"
            />
          ))}
        </div>
      )}
    </div>
  );
}

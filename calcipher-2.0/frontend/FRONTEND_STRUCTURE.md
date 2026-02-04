# Frontend Project Structure - Next.js 14 with App Router

## Directory Structure

```
frontend/
├── app/                            # App Router (Next.js 14)
│   ├── (auth)/                     # Route group for auth pages
│   │   ├── login/
│   │   │   └── page.tsx
│   │   └── register/
│   │       └── page.tsx
│   ├── (main)/                     # Route group for main app
│   │   ├── analyze/
│   │   │   └── page.tsx            # Main analysis page
│   │   ├── dashboard/
│   │   │   └── page.tsx            # User dashboard
│   │   ├── history/
│   │   │   └── page.tsx            # Question history
│   │   └── analytics/
│   │       └── page.tsx            # Performance analytics
│   ├── api/                        # API routes (if needed)
│   │   └── proxy/
│   │       └── route.ts
│   ├── layout.tsx                  # Root layout
│   ├── page.tsx                    # Home page
│   └── globals.css                 # Global styles
│
├── components/                     # Reusable components
│   ├── analysis/                   # Analysis-specific components
│   │   ├── QuestionInput.tsx
│   │   ├── OptionSelector.tsx
│   │   ├── RealTimeReasoningViz.tsx   # Live strategy visualization
│   │   ├── StrategyBreakdown.tsx
│   │   ├── ConsensusIndicator.tsx
│   │   ├── ConfidenceGauge.tsx
│   │   └── ExplanationPanel.tsx
│   ├── dashboard/                  # Dashboard components
│   │   ├── PerformanceChart.tsx
│   │   ├── SubjectHeatmap.tsx
│   │   ├── StreakDisplay.tsx
│   │   └── RecommendationCard.tsx
│   ├── visualizations/             # Data visualization components
│   │   ├── StrategyComparisonChart.tsx
│   │   ├── ConfidenceTimeline.tsx
│   │   ├── AccuracyHeatmap.tsx
│   │   └── KnowledgeGraphViz.tsx
│   ├── ui/                         # Base UI components
│   │   ├── Button.tsx
│   │   ├── Card.tsx
│   │   ├── Input.tsx
│   │   ├── Select.tsx
│   │   ├── Modal.tsx
│   │   ├── Toast.tsx
│   │   └── Tooltip.tsx
│   └── layout/                     # Layout components
│       ├── Header.tsx
│       ├── Sidebar.tsx
│       └── Footer.tsx
│
├── lib/                            # Utility libraries
│   ├── api/                        # API client
│   │   ├── client.ts               # Axios instance
│   │   ├── analysis.ts             # Analysis API calls
│   │   ├── learning.ts             # Learning API calls
│   │   └── analytics.ts            # Analytics API calls
│   ├── hooks/                      # Custom React hooks
│   │   ├── useAnalysis.ts
│   │   ├── useWebSocket.ts
│   │   ├── useUserStats.ts
│   │   └── useStrategyComparison.ts
│   ├── store/                      # State management (Zustand)
│   │   ├── analysisStore.ts
│   │   ├── userStore.ts
│   │   └── uiStore.ts
│   ├── utils/                      # Utility functions
│   │   ├── formatting.ts
│   │   ├── validation.ts
│   │   └── colors.ts
│   └── types/                      # TypeScript types
│       ├── api.ts
│       ├── analysis.ts
│       └── user.ts
│
├── public/                         # Static assets
│   ├── fonts/
│   └── images/
│
├── styles/                         # Additional styles
│   ├── animations.css
│   └── themes.css
│
├── package.json
├── tsconfig.json
├── next.config.js
├── tailwind.config.js
└── README.md
```

## package.json

```json
{
  "name": "calcipher-frontend",
  "version": "2.0.0",
  "description": "Revolutionary Question Intelligence System - Frontend",
  "private": true,
  "scripts": {
    "dev": "next dev",
    "build": "next build",
    "start": "next start",
    "lint": "next lint",
    "type-check": "tsc --noEmit"
  },
  "dependencies": {
    "next": "14.1.0",
    "react": "^18.2.0",
    "react-dom": "^18.2.0",
    
    "zustand": "^4.4.7",
    "@tanstack/react-query": "^5.17.19",
    
    "framer-motion": "^11.0.3",
    "recharts": "^2.10.3",
    "lucide-react": "^0.316.0",
    
    "d3": "^7.8.5",
    "@visx/visx": "^3.8.0",
    
    "react-hook-form": "^7.49.3",
    "zod": "^3.22.4",
    
    "react-markdown": "^9.0.1",
    "react-syntax-highlighter": "^15.5.0",
    
    "axios": "^1.6.5",
    "date-fns": "^3.0.6",
    "clsx": "^2.1.0",
    "tailwind-merge": "^2.2.0",
    
    "class-variance-authority": "^0.7.0"
  },
  "devDependencies": {
    "@types/node": "^20",
    "@types/react": "^18",
    "@types/react-dom": "^18",
    "@types/d3": "^7.4.3",
    "typescript": "^5",
    "autoprefixer": "^10.0.1",
    "postcss": "^8",
    "tailwindcss": "^3.3.0",
    "eslint": "^8",
    "eslint-config-next": "14.1.0"
  }
}
```

## tailwind.config.js

```javascript
/** @type {import('tailwindcss').Config} */
module.exports = {
  darkMode: 'class',
  content: [
    './pages/**/*.{js,ts,jsx,tsx,mdx}',
    './components/**/*.{js,ts,jsx,tsx,mdx}',
    './app/**/*.{js,ts,jsx,tsx,mdx}',
  ],
  theme: {
    extend: {
      colors: {
        // Custom color palette - Cyberpunk/Tech inspired
        primary: {
          50: '#f0f9ff',
          100: '#e0f2fe',
          200: '#bae6fd',
          300: '#7dd3fc',
          400: '#38bdf8',
          500: '#0ea5e9',
          600: '#0284c7',
          700: '#0369a1',
          800: '#075985',
          900: '#0c4a6e',
        },
        secondary: {
          50: '#fdf4ff',
          100: '#fae8ff',
          200: '#f5d0fe',
          300: '#f0abfc',
          400: '#e879f9',
          500: '#d946ef',
          600: '#c026d3',
          700: '#a21caf',
          800: '#86198f',
          900: '#701a75',
        },
        accent: {
          50: '#f0fdf4',
          100: '#dcfce7',
          200: '#bbf7d0',
          300: '#86efac',
          400: '#4ade80',
          500: '#22c55e',
          600: '#16a34a',
          700: '#15803d',
          800: '#166534',
          900: '#14532d',
        },
        neutral: {
          50: '#fafafa',
          100: '#f5f5f5',
          200: '#e5e5e5',
          300: '#d4d4d4',
          400: '#a3a3a3',
          500: '#737373',
          600: '#525252',
          700: '#404040',
          800: '#262626',
          900: '#171717',
        },
      },
      fontFamily: {
        sans: ['var(--font-geist-sans)', 'system-ui', 'sans-serif'],
        mono: ['var(--font-geist-mono)', 'monospace'],
        display: ['var(--font-display)', 'system-ui', 'sans-serif'],
      },
      animation: {
        'spin-slow': 'spin 3s linear infinite',
        'pulse-slow': 'pulse 3s cubic-bezier(0.4, 0, 0.6, 1) infinite',
        'bounce-slow': 'bounce 2s infinite',
        'fade-in': 'fadeIn 0.5s ease-in-out',
        'slide-in': 'slideIn 0.3s ease-out',
        'strategy-pulse': 'strategyPulse 2s ease-in-out infinite',
        'confidence-fill': 'confidenceFill 1.5s ease-out forwards',
      },
      keyframes: {
        fadeIn: {
          '0%': { opacity: '0' },
          '100%': { opacity: '1' },
        },
        slideIn: {
          '0%': { transform: 'translateY(-10px)', opacity: '0' },
          '100%': { transform: 'translateY(0)', opacity: '1' },
        },
        strategyPulse: {
          '0%, 100%': { opacity: '1', transform: 'scale(1)' },
          '50%': { opacity: '0.8', transform: 'scale(1.02)' },
        },
        confidenceFill: {
          '0%': { width: '0%' },
          '100%': { width: 'var(--target-width)' },
        },
      },
      boxShadow: {
        'glow-sm': '0 0 10px rgba(14, 165, 233, 0.5)',
        'glow-md': '0 0 20px rgba(14, 165, 233, 0.5)',
        'glow-lg': '0 0 30px rgba(14, 165, 233, 0.5)',
        'neon': '0 0 5px theme("colors.primary.400"), 0 0 20px theme("colors.primary.700")',
      },
    },
  },
  plugins: [],
}
```

## TypeScript Configuration (tsconfig.json)

```json
{
  "compilerOptions": {
    "target": "ES2017",
    "lib": ["dom", "dom.iterable", "esnext"],
    "allowJs": true,
    "skipLibCheck": true,
    "strict": true,
    "noEmit": true,
    "esModuleInterop": true,
    "module": "esnext",
    "moduleResolution": "bundler",
    "resolveJsonModule": true,
    "isolatedModules": true,
    "jsx": "preserve",
    "incremental": true,
    "plugins": [
      {
        "name": "next"
      }
    ],
    "paths": {
      "@/*": ["./*"],
      "@/components/*": ["./components/*"],
      "@/lib/*": ["./lib/*"],
      "@/styles/*": ["./styles/*"]
    }
  },
  "include": ["next-env.d.ts", "**/*.ts", "**/*.tsx", ".next/types/**/*.ts"],
  "exclude": ["node_modules"]
}
```

## API Client Setup (lib/api/client.ts)

```typescript
import axios, { AxiosInstance, AxiosRequestConfig } from 'axios';

const API_BASE_URL = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080';

class ApiClient {
  private client: AxiosInstance;

  constructor() {
    this.client = axios.create({
      baseURL: API_BASE_URL,
      timeout: 30000,
      headers: {
        'Content-Type': 'application/json',
      },
    });

    // Request interceptor
    this.client.interceptors.request.use(
      (config) => {
        // Add auth token if available
        const token = localStorage.getItem('auth_token');
        if (token) {
          config.headers.Authorization = `Bearer ${token}`;
        }
        return config;
      },
      (error) => Promise.reject(error)
    );

    // Response interceptor
    this.client.interceptors.response.use(
      (response) => response,
      (error) => {
        // Handle errors globally
        console.error('API Error:', error);
        return Promise.reject(error);
      }
    );
  }

  async get<T>(url: string, config?: AxiosRequestConfig): Promise<T> {
    const response = await this.client.get<T>(url, config);
    return response.data;
  }

  async post<T>(url: string, data?: any, config?: AxiosRequestConfig): Promise<T> {
    const response = await this.client.post<T>(url, data, config);
    return response.data;
  }

  async put<T>(url: string, data?: any, config?: AxiosRequestConfig): Promise<T> {
    const response = await this.client.put<T>(url, data, config);
    return response.data;
  }

  async delete<T>(url: string, config?: AxiosRequestConfig): Promise<T> {
    const response = await this.client.delete<T>(url, config);
    return response.data;
  }
}

export const apiClient = new ApiClient();
```

## WebSocket Hook (lib/hooks/useWebSocket.ts)

```typescript
import { useEffect, useRef, useState, useCallback } from 'react';

interface WebSocketMessage {
  type: string;
  data: any;
}

interface UseWebSocketOptions {
  onMessage?: (message: WebSocketMessage) => void;
  onOpen?: () => void;
  onClose?: () => void;
  onError?: (error: Event) => void;
  reconnect?: boolean;
  reconnectInterval?: number;
}

export function useWebSocket(url: string, options: UseWebSocketOptions = {}) {
  const {
    onMessage,
    onOpen,
    onClose,
    onError,
    reconnect = true,
    reconnectInterval = 3000,
  } = options;

  const wsRef = useRef<WebSocket | null>(null);
  const [isConnected, setIsConnected] = useState(false);
  const [lastMessage, setLastMessage] = useState<WebSocketMessage | null>(null);
  const reconnectTimeoutRef = useRef<NodeJS.Timeout>();

  const connect = useCallback(() => {
    try {
      const ws = new WebSocket(url);

      ws.onopen = () => {
        console.log('WebSocket connected');
        setIsConnected(true);
        onOpen?.();
      };

      ws.onmessage = (event) => {
        const message: WebSocketMessage = JSON.parse(event.data);
        setLastMessage(message);
        onMessage?.(message);
      };

      ws.onclose = () => {
        console.log('WebSocket disconnected');
        setIsConnected(false);
        onClose?.();

        if (reconnect) {
          reconnectTimeoutRef.current = setTimeout(() => {
            console.log('Reconnecting WebSocket...');
            connect();
          }, reconnectInterval);
        }
      };

      ws.onerror = (error) => {
        console.error('WebSocket error:', error);
        onError?.(error);
      };

      wsRef.current = ws;
    } catch (error) {
      console.error('Failed to connect WebSocket:', error);
    }
  }, [url, onMessage, onOpen, onClose, onError, reconnect, reconnectInterval]);

  const sendMessage = useCallback((data: any) => {
    if (wsRef.current && wsRef.current.readyState === WebSocket.OPEN) {
      wsRef.current.send(JSON.stringify(data));
    } else {
      console.warn('WebSocket is not connected');
    }
  }, []);

  const disconnect = useCallback(() => {
    if (reconnectTimeoutRef.current) {
      clearTimeout(reconnectTimeoutRef.current);
    }
    if (wsRef.current) {
      wsRef.current.close();
      wsRef.current = null;
    }
  }, []);

  useEffect(() => {
    connect();
    return () => disconnect();
  }, [connect, disconnect]);

  return {
    isConnected,
    lastMessage,
    sendMessage,
    disconnect,
  };
}
```

## State Management - Analysis Store (lib/store/analysisStore.ts)

```typescript
import { create } from 'zustand';

interface StrategyResult {
  strategyName: string;
  predictedOption: string;
  confidence: number;
  reasoning: string;
}

interface AnalysisState {
  // Current analysis
  currentQuestion: any | null;
  isAnalyzing: boolean;
  strategyResults: StrategyResult[];
  finalAnswer: any | null;
  progress: number;
  
  // Actions
  setQuestion: (question: any) => void;
  startAnalysis: () => void;
  addStrategyResult: (result: StrategyResult) => void;
  setFinalAnswer: (answer: any) => void;
  reset: () => void;
  updateProgress: (progress: number) => void;
}

export const useAnalysisStore = create<AnalysisState>((set) => ({
  currentQuestion: null,
  isAnalyzing: false,
  strategyResults: [],
  finalAnswer: null,
  progress: 0,
  
  setQuestion: (question) => set({ currentQuestion: question }),
  
  startAnalysis: () => set({
    isAnalyzing: true,
    strategyResults: [],
    finalAnswer: null,
    progress: 0,
  }),
  
  addStrategyResult: (result) => set((state) => ({
    strategyResults: [...state.strategyResults, result],
    progress: (state.strategyResults.length + 1) / 7 * 100, // 7 strategies
  })),
  
  setFinalAnswer: (answer) => set({
    finalAnswer: answer,
    isAnalyzing: false,
    progress: 100,
  }),
  
  updateProgress: (progress) => set({ progress }),
  
  reset: () => set({
    currentQuestion: null,
    isAnalyzing: false,
    strategyResults: [],
    finalAnswer: null,
    progress: 0,
  }),
}));
```

This sets up a complete, production-ready Next.js frontend with:
- Modern App Router architecture
- TypeScript for type safety
- Zustand for state management
- React Query for data fetching
- WebSocket support for real-time updates
- Beautiful Tailwind CSS configuration
- Proper project organization

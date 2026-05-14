# NammaSkillAI – Comprehensive Technical Report

## 1. Executive Summary
**NammaSkillAI** is a cutting-edge Android application designed as an AI-powered career assistant. It addresses the "skill-to-job" gap by providing personalized guidance, automated resume generation, and immersive interview simulations. The app leverages Large Language Models (LLMs) via the GitHub Models API to deliver intelligent, context-aware interactions.

---

## 2. Core Functionalities

### 2.1 AI Career Chatbot
- **Engine**: GPT-4o-mini via GitHub Models.
- **Role**: Provides real-time answers to career-related queries, guidance on career shifts, and skill development advice.
- **Implementation**: Uses a streaming-like UI interaction pattern with asynchronous network handling.

### 2.2 Course Recommendation System
- **Mechanism**: Rule-based engine combined with education-level profiling.
- **Categorization**: Specific tracks for 10th Standard, 12th Standard, and Graduates.
- **UI**: Visual cards representing different educational pathways.

### 2.3 AI Resume Generator
- **Logic**: Collects Name, Education, and Skills; constructs a structured prompt for the LLM.
- **Output**: Generates a professional summary and structured resume content that can be copied/refined.

### 2.4 Mock Interview Simulator
- **Feature**: Role-specific interview practice.
- **AI Persona**: The LLM is prompted to "Act as an interviewer," maintaining a formal and evaluative persona.
- **Feedback Loop**: Provides immediate critiques on user responses.

### 2.5 Career Insights & Analytics
- **Visualization**: Utilizes **MPAndroidChart** for data representation.
- **Charts**:
    - **Bar Charts**: Comparing market demand across different skill sets.
    - **Pie Charts**: Distribution of job opportunities and market share.
- **Customization**: Vibrant, premium color palettes with smooth animations (EaseInOutQuad).

---

## 3. Detailed Tech Stack

### 3.1 Frontend Architecture
- **Language**: Kotlin 1.9.0
- **Framework**: Jetpack (Modern Android Development).
- **Architecture Pattern**: **MVVM (Model-View-ViewModel)**.
    - **View**: Fragments with View Binding for null-safe UI access.
    - **ViewModel**: Uses `LiveData` and `MutableLiveData` for reactive UI updates.
    - **Repository**: Single source of truth pattern, abstracting API calls from ViewModels.
- **Navigation**: Single Activity Architecture using **Jetpack Navigation Component**.
- **UI/UX Design**:
    - **Material Design 3 (M3)** components.
    - **Glassmorphism**: Achieved through semi-transparent background drawables with blur-like effects.
    - **Typography**: Custom **Poppins** font family implementation for modern aesthetics.

### 3.2 Backend & API Integration
- **Networking**: **Retrofit 2.9.0** with **OkHttp 4.12.0**.
- **API Configuration**:
    - **Base URL**: `https://models.inference.ai.azure.com/`
    - **Interceptors**: Custom `AuthInterceptor` for injecting Bearer tokens and `HttpLoggingInterceptor` for debugging.
    - **Timeouts**: 30-second timeouts for connection, reading, and writing to handle LLM processing times.
- **AI Services**: GitHub Models API (GPT-4o-mini).
- **Serialization**: **Gson** for mapping JSON responses to Kotlin Data Classes.

### 3.3 Firebase Integration
- **Cloud Messaging (FCM)**: Remote push notifications for career alerts.
- **Analytics**: User event tracking and engagement metrics.
- **Services**: Configured via `google-services.json` and Firebase BOM.

---

## 4. Technical Implementation Details

### 4.1 LLM Prompt Engineering
The application uses specific system-level instructions to guide the AI:
- **Resume Generation**: Prompts are structured to ensure professional formatting.
- **Interviewer Mode**: Uses persona-based prompting: *"Act as an interviewer for [Skill] job..."*

### 4.2 Chart Implementation (MPAndroidChart)
- **BarChart**: Configured with `IndexAxisValueFormatter` for dynamic labeling and `animateY(1200)` for visual entry.
- **PieChart**: Utilizes `PercentFormatter` and `RelativeSizeSpan` for rich-text center labels ("Market Demand").
- **Styling**: Custom color hex codes (#4F46E5, #06B6D4, etc.) for a premium UI look.

### 4.3 Multilingual Support
- **Implementation**: Uses `AppCompatDelegate.setApplicationLocales`.
- **Supported Languages**: English, Hindi, Kannada.
- **Mechanism**: Dynamic locale switching at runtime without app restart.

---

## 5. Security & Build Configuration
- **API Key Management**: 
    - Keys are stored in `local.properties` (ignored by Git).
    - Injected into the app via `BuildConfig` during the Gradle build process.
- **Kotlin DSL**: `build.gradle.kts` used for managing dependencies and build logic.
- **Lifecycle Management**: Coroutines launched in `viewModelScope` ensure that network requests are cancelled when the ViewModel is cleared, preventing memory leaks.

---

## 6. Project Directory Structure
```text
com.nammaskill.ai
├── adapter/      # RecyclerView Adapters for Insights and Courses
├── data/         # Kotlin Data Classes (ChatRequest, Response, CareerInsight)
├── network/      # RetrofitClient and ApiService definitions
├── repository/   # Data handling logic (ChatRepository, InsightsRepository)
├── service/      # Firebase Messaging Service implementation
├── ui/           # Fragments (Chat, Resume, Insights, Interview)
├── utils/        # Helper classes for UI and Constants
└── viewmodel/    # MVVM ViewModels
```

---

## 7. Future Roadmap & Scaling
1. **Local Storage**: Implementing **Room Database** for caching AI responses and saving generated resumes.
2. **User Profiles**: **Firebase Authentication** for personalized data syncing.
3. **Voice Interaction**: Integrating Android Speech-to-Text for the Mock Interview module.
4. **Enhanced Data**: Real-time job market data scrapers for more accurate Insights.

---
**Report Compiled by**: NammaSkillAI Development Team
**Date**: October 2023
**Keywords**: Android, Kotlin, AI, LLM, GPT-4o-mini, MVVM, Retrofit, Material 3, MPAndroidChart

# NammaSkill AI – Smart Career Assistant

A modern Android application built with Kotlin that provides AI-powered career guidance, course recommendations, resume generation, and mock interviews using GitHub Models API.

## 🎯 Features

- **AI Chatbot**: Interactive chat interface powered by GitHub Models API (gpt-4o-mini)
- **Course Recommendations**: Rule-based course suggestions based on education level
- **Resume Generator**: AI-powered professional resume generation
- **Career Insights**: Visual charts showing job market trends and salary data
- **Mock Interview**: AI-driven interview practice with role-specific questions
- **Smart Notifications**: Firebase FCM for personalized career updates

## 🏗️ Architecture

- **MVVM Pattern**: ViewModel + LiveData + Repository
- **Material Design 3**: Modern UI with glass morphism effects
- **Retrofit**: Network layer for API calls
- **Navigation Component**: Bottom navigation with fragment navigation
- **Firebase**: Cloud Messaging for push notifications

## 📦 Dependencies

- AndroidX Core & AppCompat
- Material Design Components
- Lifecycle ViewModel & LiveData
- Navigation Component
- Retrofit2 & OkHttp
- Coroutines
- Firebase BOM
- MPAndroidChart
- Gson

## 🔧 Setup Instructions

### 1. Clone the Project

```bash
git clone <repository-url>
cd windsurf-project
```

### 2. Configure API Key

The GitHub Models API key is already configured in `local.properties`:
```
GITHUB_MODELS_API_KEY=your_api_key_here
```

⚠️ **Important**: Never commit `local.properties` to version control.

### 3. Firebase Setup

1. Create a Firebase project at [console.firebase.google.com](https://console.firebase.google.com)
2. Add an Android app with package name: `com.nammaskill.ai`
3. Download `google-services.json` and replace the placeholder in `app/google-services.json`
4. Enable Cloud Messaging in Firebase Console

### 4. Add Font Files

Download Poppins font files and place them in `app/src/main/res/font/`:
- `poppins_regular.ttf`
- `poppins_italic.ttf`
- `poppins_medium.ttf`
- `poppins_semi_bold.ttf`
- `poppins_bold.ttf`

### 5. Add Launcher Icons

Replace placeholder icons in `app/src/main/res/mipmap-*/` with your app icons.

### 6. Build and Run

```bash
./gradlew assembleDebug
# Or run in Android Studio
```

## 🤖 API Integration

### GitHub Models API

**Base URL**: `https://models.inference.ai.azure.com`

**Endpoint**: `POST /chat/completions`

**Request Body**:
```json
{
  "model": "gpt-4o-mini",
  "messages": [
    {"role": "user", "content": "Your message here"}
  ]
}
```

**Available Models**:
- gpt-4o-mini
- phi-3-mini
- mistral

## 📱 App Structure

```
app/src/main/java/com/nammaskill/ai/
├── adapter/           # RecyclerView adapters
├── data/              # Data models
├── network/           # Retrofit API service
├── repository/        # Data repositories
├── service/           # Firebase services
├── ui/                # Fragments
├── utils/             # Helper classes
├── viewmodel/         # ViewModels
└── MainActivity.kt   # Main activity
```

## 🎨 UI Features

- **Glass Morphism**: Card-based UI with translucent backgrounds
- **Material 3**: Latest Material Design components
- **Poppins Font**: Modern typography
- **Bottom Navigation**: Easy navigation between features
- **Charts**: Bar and pie charts for career insights

## 🔐 Security

- API key stored in `local.properties` (not committed to git)
- BuildConfig used to access API key at runtime
- HTTPS for all network calls

## 📝 Usage

### Course Recommendation
1. Navigate to Courses tab
2. Enter your education level (e.g., "10th", "12th", "Graduate")
3. Tap "Generate" to see recommended courses

### Resume Generator
1. Navigate to Resume tab
2. Enter your name, education, and skill
3. Tap "Generate" to create a professional resume

### Mock Interview
1. Navigate to Interview tab
2. Enter the job role/skill you're preparing for
3. Tap "Start Interview" to begin AI-powered practice

### Career Insights
1. Navigate to Insights tab
2. View interactive charts showing job demand and salary data
3. Browse detailed career information

## 🚀 Future Enhancements

- User authentication
- Save generated resumes
- Interview history
- Personalized course tracking
- More AI models support
- Offline mode

## 📄 License

This project is created for educational purposes.

## 👨‍💻 Developer

Built with ❤️ using Kotlin and Android Studio

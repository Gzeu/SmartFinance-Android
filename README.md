# 🚀 SmartFinance Android

![Android](https://img.shields.io/badge/Platform-Android-brightgreen.svg)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-blue.svg)
![Material Design 3](https://img.shields.io/badge/UI-Material%20Design%203-purple.svg)
![Jetpack Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-orange.svg)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

**SmartFinance** is a modern Android application for personal finance management, built with the latest technologies and following Material Design 3 principles.

## ✨ Features

- 📱 **Modern UI** - Jetpack Compose with Material Design 3
- 🎨 **Adaptive Design** - Dark theme and dynamic colors support
- 📊 **Smart Dashboard** - Clear visualization of balance and transactions
- 💰 **Transaction Management** - Easy adding and categorization
- 📈 **Financial Analytics** - Detailed charts and statistics
- 🔒 **Security** - Local data protection
- 🌐 **Offline-first** - Works without internet connection

## 🏗️ Architecture

### Technologies used:

- **UI**: Jetpack Compose + Material Design 3
- **Architecture**: MVVM + Clean Architecture
- **Dependency Injection**: Hilt
- **Database**: Room
- **Navigation**: Navigation Compose
- **Language**: Kotlin 100%

### Project structure:

```
app/
├── src/main/java/com/gzeu/smartfinance/
│   ├── presentation/           # UI Layer
│   │   ├── screens/           # Compose Screens
│   │   ├── navigation/        # Navigation Setup
│   │   └── theme/            # Material Design Theme
│   ├── domain/               # Business Logic
│   ├── data/                 # Data Layer
│   └── SmartFinanceApplication.kt
└── ...
```

## 📱 Screenshots

### 🌟 Welcome Screen
- Modern design with Material Design 3
- Smooth animations
- Clear call-to-action

### 📊 Dashboard
- Total balance visible
- Income vs Expenses
- Quick actions
- Recent transactions

## 🚀 How to run the project

### Prerequisites:
- Android Studio Hedgehog | 2023.1.1 or newer
- JDK 8 or newer
- Android SDK 34
- Kotlin 1.9.10+

### Steps:

1. **Clone the repository:**
```bash
git clone https://github.com/Gzeu/SmartFinance-Android.git
cd SmartFinance-Android
```

2. **Open in Android Studio:**
   - File → Open → Select project folder

3. **Sync project:**
   - Android Studio will automatically download dependencies

4. **Run the application:**
   - Press `Ctrl+R` (Windows) or `Cmd+R` (Mac)
   - Or click the ▶️ Run button

## 🎨 Design System

### Material Design 3 Colors:
- **Primary**: Purple tones for main actions
- **Surface**: Cards and adaptive background
- **Finance Colors**: Green for income, red for expenses

### Typography:
- **Headlines**: Bold font for titles
- **Body**: Standard text for content
- **Labels**: Text for buttons and actions

## 📋 Features Roadmap

- [x] ✅ Welcome Screen with Material Design 3
- [x] ✅ Dashboard with balance and transactions
- [x] ✅ Navigation with Compose Navigation
- [x] ✅ Adaptive theme (Light/Dark)
- [ ] 🔄 Add new transactions
- [ ] 🔄 Smart categorization
- [ ] 🔄 Charts and analytics
- [ ] 🔄 Data export
- [ ] 🔄 Cloud backup
- [ ] 🔄 Smart notifications

## 🛠️ Development

### Branch Strategy:
- `main` - Stable code, production-ready
- `develop` - Active development
- `feature/*` - New features

### Coding Standards:
- **Kotlin Style Guide** - Following official Kotlin guidelines
- **Clean Code** - Descriptive names, small functions
- **SOLID Principles** - Modular architecture

## 🚀 Deploy to Vercel

This project includes a web preview version that can be deployed to Vercel:

```bash
# Install Vercel CLI
npm i -g vercel

# Deploy to Vercel
vercel --prod
```

## 🤝 Contributing

Contributions are welcome! For major contributions:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**George Pricop** - *Blockchain Developer & AI Automation Specialist*
- GitHub: [@Gzeu](https://github.com/Gzeu)
- Location: Bucharest, Romania

---

⭐ **If you like the project, don't forget to give it a star!** ⭐

<div align="center">
  <img src="https://img.shields.io/github/stars/Gzeu/SmartFinance-Android?style=social" alt="GitHub stars">
  <img src="https://img.shields.io/github/forks/Gzeu/SmartFinance-Android?style=social" alt="GitHub forks">
</div>
# 🚀 SmartFinance Android

![Android](https://img.shields.io/badge/Platform-Android-brightgreen.svg)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-blue.svg)
![Material Design 3](https://img.shields.io/badge/UI-Material%20Design%203-purple.svg)
![Jetpack Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-orange.svg)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

**SmartFinance** este o aplicație Android modernă pentru gestiunea finanțelor personale, construită cu cele mai recente tehnologii și urmând principiile Material Design 3.

## ✨ Caracteristici

- 📱 **Modern UI** - Jetpack Compose cu Material Design 3
- 🎨 **Adaptive Design** - Suport pentru tema întunecată și culori dinamice
- 📊 **Dashboard inteligent** - Vizualizare clară a balanței și tranzacțiilor
- 💰 **Gestionare tranzacții** - Adăugare și categorisare facilă
- 📈 **Analiză financiară** - Grafice și statistici detaliate
- 🔒 **Securitate** - Protecție locală a datelor
- 🌐 **Offline-first** - Funcționează și fără internet

## 🏗️ Arhitectură

### Tehnologii folosite:

- **UI**: Jetpack Compose + Material Design 3
- **Arhitectură**: MVVM + Clean Architecture
- **Dependency Injection**: Hilt
- **Database**: Room
- **Navigation**: Navigation Compose
- **Language**: Kotlin 100%

### Structura proiectului:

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
- Design modern cu Material Design 3
- Animații fluide
- Call-to-action clar

### 📊 Dashboard
- Balanța totală vizibilă
- Venituri vs Cheltuieli
- Acțiuni rapide
- Tranzacții recente

## 🚀 Cum să rulezi proiectul

### Prerequisitele:
- Android Studio Hedgehog | 2023.1.1 sau mai nou
- JDK 8 sau mai nou
- Android SDK 34
- Kotlin 1.9.10+

### Pași:

1. **Clone repository-ul:**
```bash
git clone https://github.com/Gzeu/SmartFinance-Android.git
cd SmartFinance-Android
```

2. **Deschide în Android Studio:**
   - File → Open → Selectează folder-ul proiectului

3. **Sync project:**
   - Android Studio va descărca automat dependențele

4. **Rulează aplicația:**
   - Apasă `Ctrl+R` (Windows) sau `Cmd+R` (Mac)
   - Sau click pe butonul ▶️ Run

## 🎨 Design System

### Culori Material Design 3:
- **Primary**: Purple tones pentru acțiuni principale
- **Surface**: Carduri și fundal adaptive
- **Finance Colors**: Verde pentru venituri, roșu pentru cheltuieli

### Tipografie:
- **Headlines**: Font bold pentru titluri
- **Body**: Text standard pentru conținut
- **Labels**: Text pentru butoane și acțiuni

## 📋 Features Roadmap

- [x] ✅ Ecran Welcome cu Material Design 3
- [x] ✅ Dashboard cu balanța și tranzacții
- [x] ✅ Navigație cu Compose Navigation
- [x] ✅ Tema adaptivă (Light/Dark)
- [ ] 🔄 Adăugare tranzacții noi
- [ ] 🔄 Categorisare inteligentă
- [ ] 🔄 Grafice și analize
- [ ] 🔄 Export date
- [ ] 🔄 Backup cloud
- [ ] 🔄 Notificări smart

## 🛠️ Dezvoltare

### Branch Strategy:
- `main` - Codul stabil, production-ready
- `develop` - Dezvoltare activă
- `feature/*` - Funcționalități noi

### Coding Standards:
- **Kotlin Style Guide** - Urmărim ghidul oficial Kotlin
- **Clean Code** - Nume descriptive, funcții mici
- **SOLID Principles** - Arhitectură modulară

## 🤝 Contribuții

Contribuțiile sunt binevenite! Pentru contribuții majore:

1. Fork repository-ul
2. Creează un branch pentru feature (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push la branch (`git push origin feature/amazing-feature`)
5. Deschide un Pull Request

## 📄 License

Acest proiect este licențiat sub MIT License - vezi fișierul [LICENSE](LICENSE) pentru detalii.

## 👨‍💻 Autor

**George Pricop** - *Blockchain Developer & AI Automation Specialist*
- GitHub: [@Gzeu](https://github.com/Gzeu)
- Location: București, România

---

⭐ **Dacă îți place proiectul, nu uita să dai o stea!** ⭐

<div align="center">
  <img src="https://img.shields.io/github/stars/Gzeu/SmartFinance-Android?style=social" alt="GitHub stars">
  <img src="https://img.shields.io/github/forks/Gzeu/SmartFinance-Android?style=social" alt="GitHub forks">
</div>
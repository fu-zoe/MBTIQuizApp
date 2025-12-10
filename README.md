# 📘 MBTI Personality Quiz App

A cute and interactive **MBTI personality quiz app** built with **Kotlin** and **Android Studio**.  
Users answer 20 questions to determine their MBTI personality type and receive a detailed explanation page including strengths, weaknesses, and best match suggestions.

---

## ✨ Features

- 🎨 **Cute, clean UI design**
- 🌐 **English / Chinese language switching**
- 🧠 **20 MBTI-based questions**
- 📊 **Dynamic progress bar**
- 🧩 **Accurate MBTI scoring logic** (E–I, S–N, T–F, J–P)
- 🖼 **Custom-designed app icon**
- 📑 **Detailed result page** with:
    - Description
    - Strengths
    - Weaknesses
    - Best Match Personality

---

## 📱 Screenshots

### Main Screen
<img src="screenshots/main_screen.png" width="300"/>

### Question Screen
<img src="screenshots/question_screen.png" width="300"/>

### Result Screen
<img src="screenshots/result_screen.png" width="300"/>
---

## 🛠 Tech Stack

| Category | Technology |
|---------|------------|
| Language | Kotlin |
| UI | XML Layout, Material Design Components |
| Architecture | Activity-based |
| Tools | Android Studio |

---

## 📂 Project Structure
```
app/
├── java/com.example.mbtitestapp/
│ ├── MainActivity.kt
│ ├── model/
│ │ ├── MbtiProfile.kt
│ │ └── Question.kt
│ ├── ui/
│ │ ├── QuestionsActivity.kt
│ │ └── ResultActivity.kt
│ ├── utils/
│ │  ├── Constants.kt
│ │  └── LanguageManager.kt
├── res/
│ ├── layout/
│ ├── drawable/
│ ├── values/
│ └── mipmap/
```



---

## 🚀 How to Run

1. Clone this repository
2. Open the project in **Android Studio**
3. Run on emulator or physical Android device

---

## 🧸 Future Improvements

- Add animations & transitions
- Add more MBTI questions
- Add dark mode
- Add share-to-social feature

---

## 📄 License

MIT License — feel free to modify and use.

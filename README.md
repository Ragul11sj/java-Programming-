# ⚡ Brain Burst Quiz — Java Console App

A smart educational quiz game built fully in Java.
Test your knowledge across 5 categories with timers, lifelines, and scoring!

---

## 📁 Project Structure

```
BrainBurstQuiz/
└── src/
    ├── QuizGame.java        ← Main class (entry point)
    ├── Question.java        ← Question data model
    ├── QuestionBank.java    ← All 50 questions across 5 categories
    ├── Player.java          ← Player score and stats tracker
    ├── Lifeline.java        ← 3 lifeline features
    ├── Timer.java           ← Countdown timer per question
    ├── ScoreCalculator.java ← Points calculation with speed bonus
    └── UI.java              ← Terminal colors and display helpers
```

---

## ▶️ How to Compile & Run

### Step 1 — Open terminal and go to the src folder
```
cd BrainBurstQuiz/src
```

### Step 2 — Compile all Java files
```
javac *.java
```

### Step 3 — Run the game
```
java QuizGame
```

---

## 🎮 Features

- **50 Questions** across 5 categories (Science, History, Geography, Technology, Math)
- **3 Difficulty Levels**: Easy (20s), Medium (15s), Hard (10s)
- **Speed Bonus**: Faster answers = more points
- **3 Lifelines** per game:
  - ✂️ **50-50** — removes 2 wrong options
  - ⏭️ **Skip** — skip a hard question
  - ⏳ **+15s** — adds extra time
- **Streak tracking** — consecutive correct answers
- **Colour-coded terminal output** (ANSI colours)
- **Detailed results** with accuracy, best streak, avg time
- **Play again** option

---

## 📊 Scoring System

| Difficulty | Base Points | Time Limit |
|------------|-------------|------------|
| Easy       | 8 pts       | 20 seconds |
| Medium     | 12 pts      | 15 seconds |
| Hard       | 18 pts      | 10 seconds |

**Speed Bonus** = remaining seconds × 0.5  
Example: Hard difficulty, answer in 3s (7s remaining) → 18 + 3 = **21 pts**

---

## ✅ Requirements

- Java 8 or higher
- Any terminal (Command Prompt, PowerShell, Terminal on Mac/Linux)

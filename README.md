# Simple Minds: Java Quiz Application

A desktop quiz application built with **Java Swing**. The player enters a name, reads the rules, answers 10 timed multiple-choice questions on Java, and sees a final score.

**Developed by:** Deepak A
**College:** Panimalar Engineering College

---

## Features

- Login screen that takes the player's name
- Rules screen explaining how the quiz works
- 10 multiple-choice questions on Java programming
- 15-second countdown for each question. When time runs out, the quiz moves to the next question
- **50-50 Lifeline** (one use) that removes two incorrect options
- 10 marks per correct answer, with a maximum score of 100 and no negative marking
- Score screen with a **Play Again** option

## Screenshots

| Login | Rules |
|---|---|
| ![Login screen](screenshots/1-login.png) | ![Rules screen](screenshots/2-rules.png) |

| Quiz | Score |
|---|---|
| ![Quiz screen](screenshots/3-quiz.png) | ![Score screen](screenshots/4-score.png) |

## Technologies used

| Item | Details |
|---|---|
| Language | Java 17 |
| GUI | Java Swing (`JFrame`, `JLabel`, `JButton`, `JRadioButton`, `JTextField`) |
| Events | `ActionListener` |
| IDE | Apache NetBeans |

## Project structure

```
Quiz-Application-Using-Java/
├── src/
│   ├── quiz/application/
│   │   ├── Login.java      Name entry screen (program starts here)
│   │   ├── Rules.java      Rules screen
│   │   ├── Quiz.java       Questions, timer, lifeline and scoring
│   │   └── Score.java      Final score screen
│   └── icons/              Images used by the screens
├── screenshots/            Images used in this README
├── nbproject/              NetBeans project settings
├── build.xml
├── manifest.mf
└── README.md
```

## How to run

**Requirement:** JDK 17 or newer.

### Option 1: NetBeans
1. Open NetBeans and choose **File → Open Project**.
2. Select the `Quiz-Application-Using-Java` folder.
3. Right-click the project and choose **Run**. The main class is `quiz.application.Login`.

### Option 2: Command line
From the project folder:

**Windows**
```
mkdir out
javac -d out src\quiz\application\*.java
java -cp "out;src" quiz.application.Login
```

**macOS / Linux**
```
mkdir out
javac -d out src/quiz/application/*.java
java -cp "out:src" quiz.application.Login
```

The `src` folder is added to the classpath so the program can find the images in `src/icons`.

**Tip:** The window is designed for a 1920 x 1080 screen at 100% display scaling. At higher scaling the right edge of the quiz window may be cut off.

## How it works

1. `Login` collects the name and opens `Rules`.
2. `Rules` shows the instructions and opens `Quiz` when the player clicks Start.
3. `Quiz` stores the questions and answers in arrays. A countdown refreshes every second and moves to the next question when it reaches zero. The score is calculated when the player clicks Submit or when time runs out on the last question.
4. `Score` shows the result. Play Again returns to the login screen and starts a fresh game.

## Concepts practiced

- Object-oriented programming (separate classes for each screen)
- Event handling with `ActionListener`
- Swing components, absolute positioning and navigation between multiple windows
- Two-dimensional arrays for questions and answers
- Resource loading from the classpath (`ClassLoader.getSystemResource`)

## Possible improvements

- Load questions from a text or JSON file instead of hardcoding them
- Shuffle questions and add more categories
- Save high scores to a file and show a leaderboard
- Replace the fixed layout with Swing layout managers so it fits any screen size
- Replace the paint-based timer with `javax.swing.Timer`

## Author

**Deepak A**

Panimalar Engineering College

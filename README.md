# 💰 KidsSavingGoal - Android Savings Planner

A vibrant, user-friendly Android application designed to help children learn financial literacy by planning and tracking their savings goals. By providing an interactive interface, **KidsSavingGoal** encourages kids to set tangible goals, calculate weekly contributions, and stay motivated with positive reinforcement.

---

## 📸 Screenshots

| 📋 Input & Planning Form | 🎉 Savings Plan Summary |
| :---: | :---: |
| <img src="screenshots/input_screen.png" width="320" alt="KidsSavingGoal Input Screen"/> | <img src="screenshots/summary_screen.png" width="320" alt="KidsSavingGoal Summary Screen"/> |

*(To show these screenshots on GitHub, create a folder named `screenshots` in your project, save your images as `input_screen.png` and `summary_screen.png`, and upload them together with your code.)*

---

## ✨ Features

- **Personalized Experience:** Greets users by their name throughout the workflow.
- **Dynamic Goal Categories:** A dropdown selector (Spinner) featuring fun options like *Bicycle / Sports Equipment*, tailored to a child's interests.
- **Instant Savings Calculation:** Computes total projected savings instantly using clean mathematical validation:
  $$\text{Total Savings} = \text{Weekly Savings (RM)} \times \text{Duration (Weeks)}$$
- **Smart Contextual Motivation:** Displays encouraging, dynamically generated messages based on the chosen category (e.g., highlighting health and activity benefits when saving for sports equipment).
- **Proactive Micro-Tips:** Embedded, visually appealing educational banners that teach core financial habits (e.g., *"Tip: Start with small amounts! Even saving RM..."*).
- **Modern UI & UX Architecture:** Crafted using modern Android design patterns featuring soft drop shadows, intuitive input validation states, and a clean, high-contrast color scheme.

---

## 🛠️ Architecture & Tech Stack

- **Language:** Kotlin / Java (Android SDK)
- **UI Framework:** XML Layouts utilizing `CardView`, `ConstraintLayout`, `Spinner`, and material typography styling.
- **Minimum SDK:** Android API 21+ (Compatible across a wide range of devices)

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Jellyfish / Ladybug or newer
- Gradle 8.0+

### Installation
1. Clone the repository:
   ```bash
   git clone [https://github.com/YOUR_USERNAME/KidsSavingGoal.git](https://github.com/YOUR_USERNAME/KidsSavingGoal.git)
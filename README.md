# 🃏 JavaFX Flip Memory Game

A simple and fun **Memory Game** built using **JavaFX**, where players flip cards to match pairs. Perfect for practicing memory and concentration, designed with animated feedback and a clean lavender-themed UI.

---

## 📌 Features

- 🎴 16 interactive cards with flip animation
- ⏱️ Logic to detect matching card pairs
- 🎉 Celebration screen with GIF on game win
- 🎨 Clean, aesthetic lavender background and styled buttons
- 🧠 Enhances focus and memory

---

## 🖼️ Screenshots

<img width="597" height="425" alt="Screenshot 2025-08-06 at 5 17 35 PM" src="https://github.com/user-attachments/assets/e6cfdbb5-7749-487d-b8b5-1fd6366012b2" />
<img width="599" height="425" alt="Screenshot 2025-08-06 at 5 19 03 PM" src="https://github.com/user-attachments/assets/ab266553-0ba9-4de2-b060-cdea8cbab4c4" />
<img width="595" height="424" alt="Screenshot 2025-08-06 at 5 19 24 PM" src="https://github.com/user-attachments/assets/cab8995e-5126-4eda-9436-9e2867c98b67" />

---

## 🚀 How It Works

### ▶️ Game Start
- 16 cards are placed randomly face down.
- Players click two cards at a time.
- If the images match, they stay flipped.
- If not, they flip back after a delay.

### 🏆 Game Over
- Once all 7 or more pairs are matched, a celebratory screen with a GIF is displayed (`cats-in.gif`).

---

## 🧪 Technologies Used

| Tech      | Purpose                 |
|-----------|-------------------------|
| Java      | Main programming language |
| JavaFX    | GUI and UI framework     |
| FXML      | UI layout structure     |
| Maven     | Dependency management   |

---

## 📂 Project Structure

```
Memory-Game/
├── src/
│   └── main/
│       ├── java/
│       │   └── com.example.flipgame/
│       │       ├── HelloApplication.java
│       │       ├── HelloController.java
│       │       └── module-info.java
│       └── resources/
│           ├── com.example.flipgame/
│           │   ├── hello-view.fxml
│           │   └── game-view.fxml
│           └── images/
│               └── cats-in.gif
├── pom.xml
```

---

## 📥 How to Run

1. **Clone this repo:**
   ```bash
   git clone https://github.com/vaniarya/Memory-Game.git
   cd Memory-Game
   ```

2. **Open in IntelliJ IDEA (or any IDE with JavaFX support)**

3. **Ensure JavaFX is configured**:
   - Java SDK 17+
   - Maven setup (pom.xml included)

4. **Run the game**:
   - Run with Maven:
     ```bash
     mvn javafx:run
     ```

---

## 🎨 UI Theme

- **Background:** Lavender `#E6E6FA`
- **Button Panel:** soft lavender-violet `#7A77B9`
- **Flip Animations:** Smooth transitions built into controller

---

## 🙋 Author

Made with 💜 by Vani Arya  
[GitHub Profile](https://github.com/vaniarya)

---

## 📜 License

This project is open source and free to use.



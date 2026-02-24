# java-battle-game
This project is a Java-based simulation of a fantasy video game system. It focuses on implementing core Object-Oriented Programming (OOP) concepts, specifically Polymorphism and Method Overriding, to manage different types of game creatures with unique behaviors and attributes.
# Java Video Game Simulation: Polymorphism & Method Overriding

This project is a Java-based simulation of a fantasy video game system. It focuses on implementing core **Object-Oriented Programming (OOP)** concepts, specifically **Inheritance**, **Polymorphism**, and **Method Overriding**, to manage different types of game creatures with unique behaviors and attributes.

## Project Overview

The system manages players (with email and password credentials) who control various creatures. Each creature has common attributes (Name, Strength, Intelligence, Speed) and unique special traits depending on its race.

### Creature Races & Mechanics:

* **Orcs:** High strength but low intelligence and speed. Their special trait is **Dexterity**.
    * *Eating:* Increases Dexterity (+1) and Strength (+15%).
    * *Resting:* Increases Dexterity (+5%) but decreases Intelligence (-1).
* **Dwarves:** High intelligence and normal speed. Their special trait is **Damage Capacity**.
    * *Eating:* Increases Intelligence (+1) and Speed (+5%).
    * *Resting:* Increases Damage Capacity (+5%) and Speed (+1).
    * *Special Ability:* Can create weapons, increasing Strength (+20%) and Damage Capacity (+1).
* **Elves:** High intelligence and speed. Their special trait is **Power**.
    * *Eating:* Increases Intelligence (+1).
    * *Resting:* Increases Speed (+5%).
    * *Special Ability:* Archery, increasing Power (+1) and Speed (+5%).

## Key Technical Features

1.  **Polymorphism & Overriding:** The `eat()` and `rest()` methods are overridden in each subclass to reflect specific racial behaviors and attribute modifiers.
2.  **Dynamic Attribute Initialization:** Attributes are automatically initialized using random values within specific ranges based on the creature's profile (Low: 1-3, Medium: 3-7, High: 7-10).
3.  **Battle System Logic:** A specialized algorithm compares two creatures by calculating the average of their common and special attributes, triggering racial bonuses (like weapon creation or archery) during the encounter to determine the winner.
4.  **Interactive CLI Menu:** A console-based interface for:
    * Creating creatures.
    * Triggering actions (Eat/Sleep).
    * Executing battles between units.
    * Displaying creature and player statistics.

## How to Run

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/your-username/java-game-simulation.git](https://github.com/your-username/java-game-simulation.git)
    ```
2.  **Navigate to the project directory:**
    ```bash
    cd java-game-simulation
    ```
3.  **Compile the source code:**
    ```bash
    javac Main.java
    ```
4.  **Run the application:**
    ```bash
    java Main
    ```

## Requirements

* Java JDK 8 or higher.
* A Java IDE (IntelliJ IDEA, Eclipse, VS Code) or terminal.

---
Developed as a practical exercise in Object-Oriented Programming logic.

Build the project from the root folder with the following Maven command: mvn clean install

Run the project from root folder with following Maven command : mvn exec:exec

# Asteroids – Component-Based Architecture

A 2D Asteroids-style game built in Java and JavaFX with a modular, plugin-based architecture. Each part of the game (player, enemies, bullets, asteroids, collision, score) lives in its own Maven module and is discovered and loaded dynamically at runtime via Java's ServiceLoader (SPI), instead of being hardcoded together.

## Modules

- **Core** – game loop, JavaFX window, and plugin loading
- **Common** – shared interfaces and data types used by all modules
- **Player** – steering, thrust, and shooting
- **Enemy** – enemy movement and behavior
- **Bullet** – bullets
- **Asteroids** – asteroid movement and splitting
- **Collision** – collision detection between all entities, awards points
- **Score / CommonScore** – scoring system

## Tech Stack

- Java 11
- JavaFX 21
- Maven (multi-module build)
- Java ServiceLoader (SPI) for the plugin architecture
- JUnit 5 for testing

## Controls

- Up Arrow / Home – thrust forward
- Left Arrow / Page Up – rotate left
- Right Arrow / Page Down – rotate right
- Space / End – fire

## Getting Started

bash
git clone https://github.com/Husain-tech/Game-Final.git
cd Game-Final
mvn clean install
mvn exec:java

## Testing

bash
mvn test

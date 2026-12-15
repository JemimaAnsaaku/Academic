# Horror Game

## Description
HorrorGame is a console-based text horror game written in Java. You explore rooms and face demons while managing health and morale across multiple branches and endings, including scenarios involving Father, Sir Fluffykins, and hallway encounters. At the end of a run, the game generates a song tailored to how you played, reflecting your stats, how damaged you are, whether Father is alive, and other outcome details.

## Classes
### HorrorGame
Drives the main game loop, room progression (theHallway, juiceAsk, sirFluffykins, decayFace), choice prompts (getChoice, userChoice5, userChoice8), ending logic (winnerWinner), death handling (death), and ending song generation.

### Player
Stores and updates player stats including health, morale, names, survival status (alive, fatherAlive, fatherSaved), and game statistics.

### StateChanges 
Holds state and morale adjustment values applied across events and endings.

### Room
Represents room details such as room name, demon, and key features.

### Juice
Handles finding and drinking juice (juice.drink()) to adjust health and morale.

## Features
- Console input and validation (`getChoice` for integer and range checks, plus retry loops for text prompts such as YES/NO and TICKLE/DISTRACT)
- Selection (if/else and switch statements) and loop control
- Arrays and object-oriented state management
- Morale and health tracking with combat/dodge roll modifiers and multiple endings
- End-of-run song output based on your play style, remaining health/damage, whether Father is alive, and game stats
- Typewriter text effect, timed pauses, and statistics screens
- Objects and classes (HorrorGame, Player, StateChanges, Room, and Juice across packages)

## Packages
- game
- characters
- rooms
- juiceState
- statechange
- test

## Testing
- Written Test Plan: Covers the positive, boundary, and negative test cases (TC-001 through TC-044) with test steps, expected results, status, and recorded actual outcomes (including the documented failure on TC-029 in winnerWinner()).
- Automated Test Class: Java test class using check(...) assertions to verify key method logic and boundaries without Scanner prompts.

## How to Run
Run the HorrorGame class and follow the instructions shown in the console.
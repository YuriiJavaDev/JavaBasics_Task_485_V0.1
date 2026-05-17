# Adventure Game: Stream API Progress Tracker (JavaBasics_Task_485_V0.1)

## 📖 Description
Iterating over arrays using traditional `for` loops can introduce boilerplate syntax and mutable state. This project introduces the **Java Stream API** to track and display player progress in a simple adventure game. By converting a primitive `int[]` array into an `IntStream`, we process each completed level individually using the declarative `forEach` operation. This approach highlights the transition from imperative to functional programming patterns in modern Java development.

## 📋 Requirements Compliance
- **Data Sequence**: Defined an integer array representing game levels 1 through 5.
- **Stream Conversion**: Utilized `Arrays.stream()` to transform the array into a manageable data stream.
- **Element Processing**: Applied the `forEach()` terminal operation to process elements without manual loops.
- **Clean Output Architecture**: Enhanced the console output to provide clear, human-readable game progression context.

## 🚀 Architectural Stack
- Java 17+ (Stream API, Method References)

## 🏗️ Implementation Details
- **GameProgressApp**: The main driver class that streams the array data and prints the player's achievements.

## 📋 Expected result
```text
=== Hero's Journey: Completed Levels ===
Level 1 Completed
Level 2 Completed
Level 3 Completed
Level 4 Completed
Level 5 Completed
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_485/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── GameProgressApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import java.util.Arrays;

public class GameProgressApp {

    public static void main(String[] args) {

        int[] levels = {1, 2, 3, 4, 5};

        System.out.println("=== Hero's Journey: Completed Levels ===");

        Arrays.stream(levels).forEach(level -> System.out.println("Level " + level + " Completed"));
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)

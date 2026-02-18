# Substring Search Locator (JavaBasics_Task_132_V0.1)

## 📖 Description
An educational project demonstrating how to find the position of a specific word within a string using the `indexOf()` method. This is a fundamental operation for search engines and text processing applications.

## 📋 Requirements Compliance
- **Task**: Find the starting index of the word "Java" in the phrase "I love programming in Java".
- **Mechanism**: Use the `indexOf(String str)` method.

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
The `indexOf()` method scans the string from left to right. It returns the zero-based index of the first character of the first occurrence of the specified substring. If the substring is not found, the method returns $-1$.

## 📋 Expected result
```text
The word Java in the given string starts with the character 'J' which has the index: 22
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

public class Solution {
    public static void main(String[] args) {

        String phrase = "I love programming in Java";
        int position = phrase.indexOf("Java");

        System.out.println("The word Java in the given string starts with the character 'J' which has the index: " + position);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)

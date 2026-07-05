package com.chatbot;

public class ChatBot {

    public String getResponse(String input) {

        input = input.toLowerCase();

        if (input.contains("hello") || input.contains("hi")) {
            return "Hello! Nice to meet you.";
        }

        else if (input.contains("how are you")) {
            return "I'm doing great! Thanks for asking.";
        }

        else if (input.contains("your name")) {
            return "I'm Horizon AI ChatBot.";
        }

        else if (input.contains("java")) {
            return "Java is an object-oriented programming language.";
        }

        else if (input.contains("ai")) {
            return "Artificial Intelligence enables machines to think and learn.";
        }

        else if (input.contains("oop")) {
            return "OOP stands for Object-Oriented Programming.";
        }

        else if (input.contains("who created java")) {
            return "Java was created by James Gosling.";
        }

        else if (input.contains("python")) {
            return "Python is a popular high-level programming language.";
        }

        else if (input.contains("college")) {
            return "I hope you're enjoying your college journey!";
        }

        else if (input.contains("exam")) {
            return "Prepare well, revise concepts, and practice coding.";
        }

        else if (input.contains("joke")) {
            return "Why do programmers prefer dark mode? Because light attracts bugs!";
        }

        else if (input.contains("bye")) {
            return "Goodbye! Have a wonderful day!";
        }

        else {
            return "Sorry! I don't understand that question.";
        }
    }
}
package com.chatbot;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ChatBot bot = new ChatBot();
        Response response = new Response();

        System.out.println("==================================");
        System.out.println("          AI CHATBOT");
        System.out.println("==================================");
        System.out.println("Type 'bye' to exit.");

        while (true) {

            System.out.print("\nYou : ");
            String input = scanner.nextLine();

            String reply = bot.getResponse(input);

            response.displayResponse(reply);

            if (input.equalsIgnoreCase("bye")) {
                break;
            }
        }

        scanner.close();
    }
}
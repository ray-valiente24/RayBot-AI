package main;

import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String message1 = "I don't know.";
        String message2 = "Can you elaborate that.";

        String key = "/exit";
        int dailyLimit = 20;
        int numberOfPrompts = 0;

        System.out.println("Ray Chatbot v 1.4.2");
        bar();
        System.out.println("\nAI: What can I help you with today?");

        for(int i = 0; i < dailyLimit; i++){
            
            String response = rand.nextBoolean() ? message1 : message2;
            
            System.out.print("You: ");
            String prompt = sc.nextLine().toLowerCase();
            
            if (prompt.isBlank()) {
                System.out.println("Please write a prompt.");
            } else if (prompt.equals(key)) {
                break;
            } else if (prompt.equals("hello") || prompt.equals("hi")) {
                System.out.println("AI: Hi, my name is RayBot.");
            } else {
                System.out.println("AI: " + response);
            }

            numberOfPrompts++;
        }

        if(numberOfPrompts == 20){
            bar();
            System.out.println("\nYou have reached your daily limit of 20 prompts.");
        }
        System.out.println("Thank you for using RayBot AI.");

        Thread.sleep(5000);
        sc.close();
    }

    public static void bar(){
        for(int i = 0; i < 50; i++){
            System.out.print("=");
        }
    }
}
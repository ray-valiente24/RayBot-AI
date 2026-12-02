package main;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException, IOException {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        Path tokensPath = Path.of("data/tokens.json");
        List<String> messages = Files.readAllLines(Path.of("data/answers.txt"));
        String json = Files.readString(tokensPath);
        int tokens = Integer.parseInt(json.replaceAll("\\D+", ""));

        String key1 = "/exit";
        String key2 = "/tokens";
        String key2a = "/tokens --help";
        String key3 = "/help";

        System.out.println("Ray Chatbot v 1.5.1");
        bar();
        System.out.println("\nAI: What can I help you with today?");

        while (tokens > 0) {

            String response = messages.get(rand.nextInt(messages.size()));

            System.out.print("You: ");
            String prompt = sc.nextLine().toLowerCase();

            if (prompt.isBlank()) {
                System.out.println("Please write a prompt.");
                continue;
            } else if (prompt.equals(key1)) {
                break;
            } else if (prompt.equals(key2)) {
                System.out.println("SERVER: You have " + tokens + " tokens left.");
                continue;
            } else if (prompt.equals(key2a)) {
                System.out.println("SERVER: 1 prompt costs 1 token.");
                continue;
            } else if (prompt.equals(key3)) {
                System.out.println("SERVER: Visit the source code.");
                continue;
            } else if (prompt.equals("hello") || prompt.equals("hi")) {
                System.out.println("AI: Hi, my name is RayBot.");
            } else {
                System.out.println("AI: " + response);
            }

            tokens--;
            Files.writeString(tokensPath, "{\n  \"tokens\": " + tokens + "\n}");
        }

        if (tokens == 0) {
            bar();
            System.out.println("\nYou have reached your daily limit of prompts.");
        }
        System.out.println("SERVER: Thank you for using RayBot AI.");

        Thread.sleep(5000);
        sc.close();
    }

    public static void bar(){
        for(int i = 0; i < 50; i++){
            System.out.print("=");
        }
    }
}
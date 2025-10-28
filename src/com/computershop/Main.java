package com.computershop;

import com.computershop.dto.SupportRequest;
import com.computershop.observer.*;
import com.computershop.handler.*;
import com.computershop.strategy.*;
import java.util.*;

public class Main {
    private static int idCounter = 1000;

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        EventManager events = new EventManager();
        events.register(new ConsoleLogger());
        events.register(new MetricsObserver());
        events.register(new EmailNotifier());

        List<String> agents = Arrays.asList("alice_billing", "bob_security", "carol_hardware", "dennis_sales");

        RoutingStrategy faqBot = new FAQBotStrategy();
        RoutingStrategy auto = new AutoResponseStrategy();
        RoutingStrategy rr = new RoundRobinStrategy();
        RoutingStrategy skill = new SkillBasedStrategy();

        SupportHandler spam = new SpamFilterHandler(events);
        SupportHandler priority = new PriorityHandler(events);
        TriageHandler triage = new TriageHandler(events, faqBot, agents);
        SupportHandler assign = new AssignmentHandler(events);

        spam.setNext(priority).setNext(triage).setNext(assign);

        System.out.println("Welcome to the Computer Shop Support Bot!\n");

        outer:
        while (true) {
            System.out.println("Choose support type or action:");
            System.out.println("1) Hardware  2) Software  3) Sales  4) Repair  5) Switch routing strategy  6) Exit");
            System.out.print("Enter choice: ");
            String line = scanner.nextLine().trim();
            switch (line) {
                case "1": case "2": case "3": case "4":
                    String category = switch(line) { case "1" -> "Hardware"; case "2" -> "Software"; case "3" -> "Sales"; default -> "Repair"; };
                    System.out.print("Your name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Describe your issue: ");
                    String text = scanner.nextLine().trim();
                    String id = "SR-" + (idCounter++);
                    SupportRequest req = new SupportRequest(id, name.isEmpty()?"guest":name, category, text);
                    System.out.println("\n[Bot] Processing your request...");
                    triage.setRoutingStrategy(faqBot); // keep FAQ first; triage uses current strategy
                    spam.handle(req);
                    System.out.println("Final: " + req.summary() + "\n");
                    break;
                case "5":
                    System.out.println("Choose routing strategy: 1) FAQ Bot 2) AutoResponse 3) SkillBased 4) RoundRobin");
                    System.out.print("> ");
                    String s = scanner.nextLine().trim();
                    switch(s) {
                        case "1": triage.setRoutingStrategy(faqBot); System.out.println("Strategy -> FAQ Bot\n"); break;
                        case "2": triage.setRoutingStrategy(auto); System.out.println("Strategy -> AutoResponse\n"); break;
                        case "3": triage.setRoutingStrategy(skill); System.out.println("Strategy -> SkillBased\n"); break;
                        case "4": triage.setRoutingStrategy(rr); System.out.println("Strategy -> RoundRobin\n"); break;
                        default: System.out.println("Invalid choice\n");
                    }
                    break;
                case "6":
                    System.out.println("Goodbye — thanks for using Computer Shop Support Bot.");
                    break outer;
                default:
                    System.out.println("Invalid choice, try again.\n");
            }
        }

        scanner.close();
    }
}

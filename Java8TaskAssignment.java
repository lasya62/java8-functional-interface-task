package org.example.java8refresher;

import java.util.function.Function;

// 1. Definition of the Custom Functional Interface
@FunctionalInterface
interface GreetingService {
    void printMessage(String message);
}

public class Java8TaskAssignment {

    public static void main(String[] args) {
        
        // ==========================================
        // PART 1: Pricing Logic (Using Lambda & Function)
        // ==========================================
        double originalPrice = 100.0;

        // Lambda 1: Takes price, returns price with 10% discount applied (keeps 90%)
        Function<Double, Double> applyDiscount = price -> price * 0.90;

        // Lambda 2: Takes discounted price, returns price with 18% GST added
        Function<Double, Double> applyGST = price -> price * 1.18;

        // Execute the calculations
        double discountedPrice = applyDiscount.apply(originalPrice);
        double finalPrice = applyGST.apply(discountedPrice);

        // Print the pricing results
        System.out.println("Original Price: $" + originalPrice);
        System.out.println("Price after 10% Discount: $" + discountedPrice);
        System.out.println("Final Price after 18% GST: $" + finalPrice);
        System.out.println("------------------------------------------------");

        // ==========================================
        // PART 2: Greeting Service Implementations
        // ==========================================

        // Approach A: Using an Anonymous Class (The old way)
        GreetingService anonymousGreeting = new GreetingService() {
            @Override
            public void printMessage(String message) {
                System.out.println("Anonymous Class approach says: " + message);
            }
        };

        // Approach B: Using a Lambda Expression (The clean Java 8 way)
        GreetingService lambdaGreeting = message -> System.out.println("Lambda expression approach says: " + message);

        // Run both greetings to print "Hello World"
        anonymousGreeting.printMessage("Hello World");
        lambdaGreeting.printMessage("Hello World");
    }
}
package com.pluralsight;
import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("What size do you want your sandwich? 1 is Regular and 2 is Large.");
        System.out.print("\nChoose 1 or 2: ");
        int sandwichSize = scanner.nextInt();

        scanner.nextLine();

        System.out.print("\nDo you want your sandwich loaded?(yes/no) ");
        String isLoaded = scanner.nextLine();

        System.out.print("\nHow old are you? ");
        int userAge = scanner.nextInt();

        scanner.close();

        double totalCost = 0;
        if (sandwichSize == 1){
            totalCost = 5.45;
            if (isLoaded.equalsIgnoreCase("yes")){
                totalCost += 1;
            }
        } else if (sandwichSize == 2) {
            totalCost = 8.95;
            if (isLoaded.equalsIgnoreCase("yes")){
                totalCost += 1.75;
            }
        } else{
            System.out.println("We don't have that size here!");
        }

        if (userAge <= 17) {
            totalCost =  totalCost - (totalCost * .1);
        } else if (userAge >= 65){
            totalCost = totalCost - (totalCost * .2);
        }

        System.out.println("Your sandwich is $" + totalCost);

    }
}

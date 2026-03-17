/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.Practica06_Ricard to edit this template
 */
package Practica06_Ricard;

/**
 *
 * @author ricardmararm
 */
import java.util.Scanner;

public class Practica06_Ricard {

    public static void main(String[] args) {

        int grade = 0;
        System.out.println("\nMenu:\nExercise 1:\nExercise 2:\nExercise 3:\nExercise 4:\nExercise 5:\nEnter option:");

        Scanner sc = new Scanner(System.in);
        int exerciseNum = sc.nextInt();

        switch (exerciseNum) {

            case 1:
                System.out.println("Question 1: What is the output of 'System.out.println(5 + 3);'?");
                System.out.println("a) 53 \nb) 8 \nc) 5+3 \nd) Error \nAnswer:");
                String answer1 = sc.next();

                if (answer1.equals("b")) {
                    grade = grade + 1;
                }

                System.out.println("Question 2: Which keyword is used to create a class in Java?");
                System.out.println("a) class \nb) create \nc) new \nd) method \nAnswer:");
                String answer2 = sc.next();

                if (answer2.equals("a")) {
                    grade = grade + 1;
                }

                System.out.println("Question 3: What data type is used to create a variable that should store text?");
                System.out.println("a) myString \nb) String \nc) Txt \nd) Text \nAnswer:");
                String answer3 = sc.next();

                if (answer3.equals("d")) {
                    grade = grade + 1;
                }

                System.out.println("Question 4: How do you start the main method in Java?");
                System.out.println("a) public void main() \nb) public static void main() \nc) main() \nd) static void main() \nAnswer:");
                String answer4 = sc.next();

                if (answer4.equals("b")) {
                    grade = grade + 1;
                }

                System.out.println("Question 5: What is the correct way to create a variable of type int?");
                System.out.println("a) int num = 5 \nb) integer num = 5 \nc) num int = 5 \nd) num = int 5 \nAnswer:");
                String answer5 = sc.next();

                if (answer5.equals("a")) {
                    grade = grade + 1;
                }
                System.out.println("Final grade " + grade);
                break;

            case 2:
                System.out.println("Enter a 3-digit number:");
                String capinumber = sc.next();
                int position = 1;
                char firstDigit = capinumber.charAt(0);
                char thirdDigit = capinumber.charAt(2);
                if (firstDigit == thirdDigit) {
                    System.out.println("The number is capicua");
                } else {
                    System.out.println("The number is not capicua");
                }

                break;

            case 3:
                System.out.println("Enter a number:");
                String number = sc.next();

                int length = number.length();
                if (number.startsWith("-")) {
                    length = length - 1;
                }

                if (length <= 5) {
                    System.out.println("The number has " + length + " digits.");
                } else {
                    System.out.println("The number is too long to be considered");
                }
                break;

            case 4:
                System.out.println("Enter day of the week:");
                String day = sc.next().toLowerCase();

                System.out.println("Enter time (HH MM):");
                int hour = sc.nextInt();
                int minutes = sc.nextInt();

                int minsPerDay = 1440;
                int minsFriday = 900;
                int minsCurrentDay = hour * 60 + minutes;
                int daysUntilFriday = 0;
                switch (day) {
                    case "monday":
                        daysUntilFriday = 4;
                        break;
                    case "tuesday":
                        daysUntilFriday = 3;
                        break;
                    case "wednesday":
                        daysUntilFriday = 2;
                        break;
                    case "thursday":
                        daysUntilFriday = 1;
                        break;
                    case "friday":
                        daysUntilFriday = 0;
                        break;
                }

                int minsToWeekend = (daysUntilFriday * minsPerDay + minsFriday) - minsCurrentDay;

                if (day.equals("friday") && minsCurrentDay >= minsFriday) {
                    System.out.println("The weekend has already started!");
                } else if (daysUntilFriday >= 0) {
                    System.out.println("Minutes until weekend: " + minsToWeekend);
                }

                break;

            case (5):

                System.out.println("Enter the taxable base:");
                double taxBase = sc.nextDouble();
                System.out.println("Enter the TAX type (general, reduced, super-reduced):");
                String taxRate = sc.next().toLowerCase();
                System.out.println("Enter the promo code (nopromo, half, fixDiscount, percentage):");
                String promo = sc.next().toLowerCase();
                double taxedPrice = 0.0;
                double taxAmount = 0.0;
                double promoPrice = 0.0;
                double discount = 0.0;

                System.out.printf("Taxable base:      %.2f%n", taxBase);

                switch (taxRate) {
                    case "general":
                        taxAmount = taxBase * 0.21;
                        taxedPrice = taxBase + taxAmount;
                        System.out.printf("TAX(21%%):          %.2f%n", taxAmount);
                        break;
                    case "reduced":
                        taxAmount = taxBase * 0.10;
                        taxedPrice = taxBase + taxAmount;
                        System.out.printf("TAX(10%%):          %.2f%n", taxAmount);
                        break;
                    case "super-reduced":
                        taxAmount = taxBase * 0.04;
                        taxedPrice = taxBase + taxAmount;
                        System.out.printf("TAX(4%%):           %.2f%n", taxAmount);
                        break;
                }

                System.out.printf("Price with taxes:   %.2f%n", taxedPrice);

                switch (promo) {
                    case "nopromo":
                        promoPrice = taxedPrice;
                        discount = 0.0;
                        break;

                    case "half":
                        discount = taxedPrice * 0.5;
                        promoPrice = taxedPrice - discount;
                        System.out.printf("Promo code (half):  -%.2f%n", discount);
                        break;
                    case "fixdiscount":
                        discount = 5.0;
                        promoPrice = taxedPrice - discount;
                        System.out.printf("Promo code (fixDiscount): -%.2f%n", discount);
                        break;
                    case "percentage":
                        discount = taxedPrice * 0.05;
                        promoPrice = taxedPrice - discount;
                        System.out.printf("Promo code (percentage):  -%.2f%n", discount);
                        break;
                }
                System.out.printf("TOTAL:              %.2f%n", promoPrice);
                break;

        }
    }
}

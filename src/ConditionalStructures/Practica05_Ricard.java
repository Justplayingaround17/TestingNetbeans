/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ConditionalStructures;

/**
 *
 * @author ricardmararm Write a program that asks the user for a day of the week
 * (as a string, e.g., 'Monday') and responds with the subject scheduled as the
 * first class of the day. The possible values are PROG, ENT, SIST, BBDD, HTML,
 * IPO1, SO, or ANG.
 */
import java.util.Scanner;

public class Practica05_Ricard {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Please select an exercise (1-5): ");
        int exerciseNumber = sc.nextInt();

        switch (exerciseNumber) {

            case 1:
                System.out.println("Enter a day of the week: ");
                String day = sc.next().toLowerCase();

                switch (day) {
                    case "monday":
                        System.out.println("The first subject of the day is BBDD");
                        break;

                    case "tuesday":
                        System.out.println("The first subject of the day is PROG");
                        break;

                    case "wednesday":
                        System.out.println("The first subject of the day is PROG");
                        break;

                    case "thursday":
                        System.out.println("The first subject of the day is SIST");
                        break;

                    case "friday":
                        System.out.println("The first subject of the day is HTML");
                        break;
                }
                break;

            case 2:
                System.out.println("Enter the current hour (0-24): ");
                String hourInput = sc.next();
                int hour = Integer.parseInt(hourInput);

                if (hour >= 6 && hour <= 12) {
                    System.out.println("Good morning");
                } else if (hour >= 13 && hour <= 20) {
                    System.out.println("Good afternoon");
                } else if (hour >= 21 && hour <= 24) {
                    System.out.println("Good night");
                } else {
                    System.out.println("You should be sleeping now!");
                }
                break;

            case 3:
                System.out.println("Please enter a number (1-7): ");
                String numberInput = sc.next();
                int number = Integer.parseInt(numberInput);
                String text = "The corresponding day is ";

                switch (number) {

                    case 1:
                        System.out.println(text + "Monday.");
                        break;
                    case 2:
                        System.out.println(text + "Tuesday.");
                        break;
                    case 3:
                        System.out.println(text + "Wednesday.");
                        break;
                    case 4:
                        System.out.println(text + "Thursday.");
                        break;
                    case 5:
                        System.out.println(text + "Friday.");
                        break;
                    case 6:
                        System.out.println(text + "Saturday.");
                        break;
                    case 7:
                        System.out.println(text + "Sunday.");
                        break;
                }
                break;

            case 4:
                System.out.println("Enter the number of  weekly hours worked: ");
                String hoursWorkedInput = sc.next();
                int hoursWorked = Integer.parseInt(hoursWorkedInput);
                int extraHours = (hoursWorked - 40);
                if (hoursWorked <= 40) {
                    int Salary = (hoursWorked * 10);
                    System.out.println("The total weekly wage is " + Salary + "EUR");
                } else {
                    int SalaryTotal = (extraHours * 12) + 400;
                    System.out.println("The total weekly wage is " + SalaryTotal + "EUR");
                }
                break;

            case 5:
                System.out.println("Enter day of birth: ");
                String DayBDInput = sc.next();
                int DayBD = Integer.parseInt(DayBDInput);
                System.out.println("Enter the month of birth: ");
                String month = sc.next().toLowerCase();
                String frase = "Your horoscope is ";

                switch (month) {

                    case "january":
                        if (DayBD < 20) {
                            System.out.println(frase + "Capricornus.");
                        } else {
                            System.out.println(frase + "Aquarius.");
                        }
                        break;
                        
                    case "february":
                        if (DayBD < 18) {
                            System.out.println(frase + "Aquarius.");
                        } else {
                            System.out.println(frase + "Piscis.");
                        }
                        break;
                        
                    case "march":
                        if (DayBD < 21) {
                            System.out.println(frase + "Piscis.");
                        } else {
                            System.out.println(frase + "Aries.");
                        }
                        break;
                        
                    case "april":
                        if (DayBD < 20) {
                            System.out.println(frase + "Aries.");
                        } else {
                            System.out.println(frase + "Taurus.");
                        }
                        break;
                        
                    case "may":
                        if (DayBD < 20) {
                            System.out.println(frase + "Taurus.");
                        } else {
                            System.out.println(frase + "Gemini.");
                        }
                        break;
                        
                    case "june":
                        if (DayBD < 20) {
                            System.out.println(frase + "Gemini.");
                        } else {
                            System.out.println(frase + "Cancer.");
                        }
                        break;
                        
                    case "july":
                        if (DayBD < 20) {
                            System.out.println(frase + "Cancer.");
                        } else {
                            System.out.println(frase + "Leo.");
                        }
                        break;
                        
                    case "august":
                        if (DayBD < 20) {
                            System.out.println(frase + "Leo.");
                        } else {
                            System.out.println(frase + "Virgo.");
                        }
                        break;
                        
                    case "september":
                        if (DayBD < 20) {
                            System.out.println(frase + "Virgo.");
                        } else {
                            System.out.println(frase + "Libra.");
                        }
                        break;
                        
                    case "october":
                        if (DayBD < 20) {
                            System.out.println(frase + "Libra.");
                        } else {
                            System.out.println(frase + "Scorpio.");
                        }
                        break;
                        
                    case "november":
                        if (DayBD < 20) {
                            System.out.println(frase + "Scorpio.");
                        } else {
                            System.out.println(frase + "Sagitarius.");
                        }
                        break;
                        
                    case "december":
                        if (DayBD < 20) {
                            System.out.println(frase + "Sagitarius.");
                        } else {
                            System.out.println(frase + "Capricornus.");
                        }
                        break;
                }
                break;
        }
    }
}

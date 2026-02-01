package org.example.hw;
import java.util.Scanner;

public class StaticEx {

            static int totalFruits = 0;

            public static void main(String[] args) {

                Scanner sc = new Scanner(System.in);
                int choice;

                System.out.println("What do you want to eat?");
                System.out.println("1 - Apple 🍎");
                System.out.println("2 - Banana 🍌");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        eatApple();
                        break;
                    case 2:
                        eatBanana();
                        break;
                    default:
                        System.out.println("Wrong choice!");
                }

                System.out.println("Total fruits eaten: " + totalFruits);
                sc.close();
            }

            public static void eatApple() {
                System.out.println("You ate an apple 🍎");
                totalFruits++;
            }

            public static void eatBanana() {
                System.out.println("You ate a banana 🍌");
                totalFruits++;
            }
        }

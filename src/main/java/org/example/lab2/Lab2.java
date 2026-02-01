package org.example.lab2;
import java.util.Random;
import java.util.Scanner;
public class Lab2 {
    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            Random rand = new Random();
            String choice;

            do {
                System.out.print("Enter student name: ");
                String name = sc.nextLine();

                System.out.print("Enter number of subjects: ");
                int n = sc.nextInt();
                sc.nextLine();

                String[] subjects = new String[n];
                int[] grades = new int[n];

                for (int i = 0; i < n; i++) {
                    System.out.print("Enter subject name: ");
                    subjects[i] = sc.nextLine();

                    grades[i] = rand.nextInt(5) + 1; // 1–5
                }

                int sum = 0;
                System.out.println("Report card for " + name + ":");

                for (int i = 0; i < n; i++) {
                    System.out.println(subjects[i] + ": " + grades[i]);
                    sum += grades[i];
                }

                double gpa = (double) sum / n;
                System.out.println("GPA: " + gpa);

                System.out.print("Do you want to continue? (yes/no): ");
                choice = sc.nextLine().toLowerCase();

            } while (choice.equals("yes") || choice.equals("y"));

            System.out.println("Goodbye!");

        }
    }


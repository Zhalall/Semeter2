package org.example.hw;

public class FinalEx {
        public static void main(String[] args) {

            int result = add(10, 5);
            System.out.println("Result: " + result);
        }

        public static int add(final int a, final int b) {

            // a = 20; // ❌ ОШИБКА: final parameter
            // b = 30; // ❌ ОШИБКА

            return a + b;
        }
    }
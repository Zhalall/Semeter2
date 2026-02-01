package org.example.hw;

import java.util.Arrays;
import java.util.Scanner;

public class ListStrEx {
    static void main() {

        Scanner sc = new Scanner(System.in);

        String[][] strings = new String[2][5];
        for (int i = 0; i < strings.length; i++) {
            for (int k = 0; k < strings[i].length; k++) {
                strings[i][k] = sc.nextLine();
            }
        }
        System.out.println(Arrays.deepToString(strings));
    }
}

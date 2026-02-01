package org.example.firstLesson;

public class ArrayEx {
    public static void main(String[] args) {
        int[] array = new int[3];

        int[] arrayWithElements = {2, 3, 4};
        for (int i = 0; i < arrayWithElements.length; i++) {
            arrayWithElements[i] = i;
            System.out.print(arrayWithElements[i] + " ");
        }

        for (int i = 0; i < array.length; i++) {
            array[i] = i;
            System.out.println(array[i]);
        }
    }
}

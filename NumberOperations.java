package yenipabka;

import java.util.Scanner;

public class NumberOperations {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.println("enter number");
        int number = sc.nextInt();

        if (number > 0) {
            for (int i = 1; i <= number; i++) {

                System.out.println(i);

            }
        } else {
            System.out.println("enter a positive number");

        }

    }
}

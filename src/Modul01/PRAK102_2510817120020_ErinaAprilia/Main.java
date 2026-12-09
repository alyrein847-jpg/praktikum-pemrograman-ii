package Modul01.PRAK102_2510817120020_ErinaAprilia;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan input: ");
        int startingNum = input.nextInt();

        int i = 0;
        while (i <= 10) {
            int output;

            if (startingNum % 5 == 0) {
                output = (startingNum / 5) - 1;
            } else {
                output = startingNum;
            }

            if (i < 10) {
                System.out.print(output +", ");
            }
            else if(i == 10) {
                System.out.print(output);
            }
            startingNum++;
            i++;
        }
    }
}
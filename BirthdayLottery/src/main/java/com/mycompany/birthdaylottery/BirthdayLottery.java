/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.birthdaylottery;

/**
 *
 * @author user
 */
import java.util.Scanner;

public class BirthdayLottery {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Define the five sets
        int[][] sets = {
            {1, 3, 5, 7, 9, 11, 13, 15, 17, 19, 21, 23, 25, 27, 29, 31},     // Set 1 → +1
            {2, 3, 6, 7, 10, 11, 14, 15, 18, 19, 22, 23, 26, 27, 30, 31},     // Set 2 → +2
            {4, 5, 6, 7, 12, 13, 14, 15, 20, 21, 22, 23, 28, 29, 30, 31},     // Set 3 → +4
            {8, 9, 10, 11, 12, 13, 14, 15, 24, 25, 26, 27, 28, 29, 30, 31},   // Set 4 → +8
            {16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31}  // Set 5 → +16
        };

        int birthday = 0;

        System.out.println("🎉 Welcome to the Birthday Lottery!");
        System.out.println("Answer with Y (yes) or N (no) if your birthday appears in each set.\n");

        for (int i = 0; i < sets.length; i++) {
            System.out.print("Set " + (i + 1) + ": ");
            for (int num : sets[i]) {
                System.out.print(num + " ");
            }
            System.out.print("\nIs your birthday in this set? (Y/N): ");
            String response = scanner.next().trim().toUpperCase();

            if (response.equals("Y")) {
                birthday += Math.pow(2, i); // Add 2^i if user says yes
            }
        }

        System.out.println("\n🎈 Your birthday is on the " + birthday + "th!");
    }
}
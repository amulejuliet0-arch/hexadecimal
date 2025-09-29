/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hexadecimaltodecimal;
import java.util.Scanner;
/**
 *
 * @author user
 */
public class HEXADECIMALTODECIMAL {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for a single hexadecimal digit
        System.out.print("Enter a single hexadecimal digit (0–9, A–F): ");
        char hexChar = scanner.next().toUpperCase().charAt(0);

        int decimalValue;

        if (hexChar >= '0' && hexChar <= '9') {
            decimalValue = hexChar - '0';
        } else if (hexChar >= 'A' && hexChar <= 'F') {
            decimalValue = hexChar - 'A' + 10;
        } else {
            System.out.println("Invalid hexadecimal digit.");
            return;
        }

        System.out.println("Decimal value: " + decimalValue);
    }
}
    


/*
 * Name: Letter to telephone number mapper
 * Purpose: To accept a charactar as input and then respond with the number it would 
 correspond with on the international standard maping found on telephones.
 * Programmer: Biruk Yidnekachew
 * Date: 3 September 2025
 */

 // Imports Scanner for input
import java.util.Scanner;

public class Exercise04_15 {
    public static void main(String[] args){
        // Declares Scanner object
        Scanner keyboard = new Scanner(System.in);
      
        // Declares variable which will contain user input of letter
        char letter;

        // Assigns value to letter variable based on user input
            System.out.print("Enter a letter: ");
            letter = keyboard.next().charAt(0);

        // CoMmEnT
        switch(Character.toLowerCase(letter)) {
            case 'a':
            case 'b':
            case 'c': System.out.println("Corresponds to 2 on a telephone"); break;
            case 'd':
            case 'e':
            case 'f': System.out.println("Corresponds to 3 on a telephone"); break;
            case 'g':
            case 'h':
            case 'i': System.out.println("Corresponds to 4 on a telephone"); break;
            case 'j':
            case 'k':
            case 'l': System.out.println("Corresponds to 5 on a telephone"); break;
            case 'm':
            case 'n':
            case 'o': System.out.println("Corresponds to 6 on a telephone"); break;
            case 'p':
            case 'q':
            case 'r': 
            case 's': System.out.println("Corresponds to 7 on a telephone"); break;
            case 't':
            case 'u':
            case 'v': System.out.println("Corresponds to 8 on a telephone"); break;
            case 'w':
            case 'x':
            case 'y':
            case 'z': System.out.println("Corresponds to 9 on a telephone"); break;
        }
    }
}
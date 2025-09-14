import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;
import java.util.Scanner;

public class Training {

    public static void main(String[] args){


      ArrayList inputs = new ArrayList();
        Scanner userInput = new Scanner(System.in);

        while (true) {
            System.out.println("Enter something: ");
            String input = userInput.nextLine();
            inputs.add(input);  // add actual text to list

            System.out.println("Would you like to exit? (yes/no): ");
            String choice = userInput.nextLine();  // take yes/no input

            if (choice.equalsIgnoreCase("yes")) {  // check ignoring case
                break;
            }
        }

        System.out.println("You entered: " + inputs);
    }  }


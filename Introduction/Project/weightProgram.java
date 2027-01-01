package Project;

import java.util.*;

public class weightProgram {
    public static void main(String[] args) {
        // Weight conversion programm
        Scanner scanner = new Scanner(System.in);

        // declare variables
        String wa7da;
        int option;
        double weight;

        // welocme
        System.out.println("Weight conversion programm :");
        System.out.println("choice 1 to convers to lbs");
        System.out.println("choice 2 to convers to Kgs");
        // ask for choice
        System.out.print("choose a option :");
        option = scanner.nextInt();

        double newWeight;

        if (option == 1) {
            // ask for the weight
            System.out.print("entre your weight :");
            weight = scanner.nextDouble();

            wa7da = "lbs";
            newWeight = weight * 2.20462;

            System.out.println("The wight in " + wa7da + " is :" + newWeight + wa7da);
        } else if (option == 2) {
            // ask for the weight
            System.out.print("entre your weight :");
            weight = scanner.nextDouble();

            wa7da = "kgs";
            newWeight = weight * 0.453592;

            System.out.println("The wight in " + wa7da + " is :" + newWeight + wa7da);
        } else {
            System.err.println("That was not a valid choice");
        }

        scanner.close();
    }
}

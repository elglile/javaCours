package Project;

import java.util.*;

public class temperatureConversionProgram {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double temp;
        double NewTemp ;
        String tempUnit;

        System.out.print("Temperature is in Celsius or Fahrenheit (C/F): ");
        tempUnit = scanner.next().toUpperCase();


        System.out.print("Entre The temperature : ");
        temp = scanner.nextDouble();
        
        // var = (cond) ? istrue : isfalse;
        NewTemp = (tempUnit.equals("C")) ?  (temp * 9 / 5) + 32 : tempUnit.equals("F") ? (temp - 32) * 5 / 9 : Double.NaN; 
        System.out.printf("you temperature is Fahrenheit is : %.1 %sf" , NewTemp , tempUnit);

    /*
    
        
        if (tempUnit.equals("C")) { // use equals no "==", becose that methode to Compares String content 
            System.out.print("Entre The temperature : ");
            temp = scanner.nextDouble();
            NewTemp = (temp * 9 / 5) + 32;
            tempUnit = "C";
            
        } else if (tempUnit.equals("F")) {
            System.out.println("Entre The temperature : ");
            temp = scanner.nextDouble();
            NewTemp = (temp - 32) * 5 / 9;
            tempUnit = "F";
        } else {
            System.out.println("Invalid temperature unit!");
            System.exit(0);
            return; 
        }

        System.out.println("you temperature is Fahrenheit is : " + NewTemp + tempUnit);
        

        */
        scanner.close();
    }
}

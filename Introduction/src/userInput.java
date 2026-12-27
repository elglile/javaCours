import java.util.Scanner;

public class userInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("enter your name: ");
        String name = scanner.nextLine();  // use jsut next to desply the repond befor space 
        
        System.out.print("entre your age : ");
        int age = scanner.nextInt();

        System.out.print("what is your gpa :");
        double gpa = scanner.nextDouble();

        System.out.print(" Are you a student (true / flase): ");
        boolean isStudent = scanner.nextBoolean();

        System.out.println("hello " + name );
        System.out.println("your age is :" + age);
        System.out.println("your gpa is : " + gpa);
        if (isStudent = true) {
            System.out.println("Student");
        }
        else System.out.println("not student");
        scanner.close();
    }

    /*
    in that part of the cour have a problem 
    When we ask the user to enter a number (int or double) before a String, 
    the program may skip the String input.
    why that ?
        
    in the execution, the user enters a number and presses Enter.
    Java read the input like this:
    20\n
    The nextInt() method reads only the number 20, while the \n (newline character) stay in the input buffer.
    When the program executes nextLine(), it finds the remaining \n, reads it immediately, and skep the enxt line.
    so teh solution is add after ask about a nbr that code : scanner.nextLine();

    System.out.print("entre your age : ");
    int age = scanner.nextInt();
    scanner.nextLine(); // Consume the remaining newline
    
    System.out.print("enter your name: ");
    String name = scanner.nextLine();   
        
    System.out.println("hello " + name );
    System.out.println("your age is :" + age);

    the solution is 


    */
}

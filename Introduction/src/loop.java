import java.util.*;


public class loop {
    public static void main(String[] args) {
        // # while loop = use to desplay some thing if the condition note true like 

        Scanner scanner = new Scanner(System.in);

        System.out.print("What is your name? ");
        String name = scanner.nextLine();

        while (name.isEmpty() || name.length()<4 || name.length()>12  || !name.matches("[a-zA-Z]+") ) {
                System.out.print("What is your name? ");
                name = scanner.nextLine();
        }
        System.out.println(name);


        scanner.close();

    }
}

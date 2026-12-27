import java.util.Scanner;

public class ifStatement {
    public static void main(String[] args) {
        // if statement = test methodes work with the true/faalse logic
        Scanner scanner = new Scanner(System.in);

        String name;
        System.out.print("entre you name : ");
        name = scanner.nextLine();

        int age;
        System.out.print("entre you age : ");
        age = scanner.nextInt();

        // name condition
        if (name.isEmpty()) {
            System.out.println("you did not entre you name ");
        } else
            System.out.println(name);
        // age condition
        if (age >= 18) {
            System.out.println("you have aceess");
        } else if (age < 0) {
            System.out.println("age error");
        } else
            System.out.println("you are stile as hild");

        scanner.close();
    }
}

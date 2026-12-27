import java.util.Scanner;

public class shoppingCartProgram {
    public static void main(String[] args) {
        // SHoping Cart Program

        Scanner scanner = new Scanner(System.in);

        String ithem;
        double price;
        int quentity;
        char currency = '$';
        double total;

        System.out.print("what do you wont to by : ");
        ithem = scanner.nextLine();
        System.out.print("what is price of eatch : ");
        price = scanner.nextDouble();
        System.out.print("How meany : ");
        quentity = scanner.nextInt();

        total = price * quentity;
        System.out.println("you Wont to by " + quentity + " " + ithem+ "/s");
        System.out.println("\n your total is " + total + currency);

        scanner.close();

    }
}

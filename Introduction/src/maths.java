import java.util.*;

public class maths {
    public static void main(String[] args) {
        System.out.println(Math.PI);
        System.out.println(Math.E);
        System.out.println(Math.E);

        double res;
        System.out.println(Math.pow(2, 3));

        res = Math.abs(-3); // positiv value
        System.out.println(res);

        System.out.println(Math.sqrt(9)); // jdr moraba3

        System.out.println(Math.round(3.3)); // ktrod l value l 9ma lmo9araba ta3ha
        System.out.println(Math.ceil(3.3)); // ktrod l value l 9ma lmo9araba liha lkbira
        System.out.println(Math.floor(3.3)); // trod l value l 9ma lmo9araba liha s4ir

        System.out.println(Math.max(10, 12));
        System.out.println(Math.min(10, 12));

        // HYPOTHENUSE c = Math.sqrt(a² + b²)
        Scanner scanner = new Scanner(System.in);

        double a;
        double b;
        double c;

        System.err.print("entre the value of first dl3 a :");
        a = scanner.nextDouble();

        System.err.print("entre the value of seconde dl3 b :");
        b = scanner.nextDouble();

        c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));

        System.out.println(c+ "cm²");
        System.out.printf("%.1f cm² \n" , c ); // use f to choice nbrs after . 1,2,3.... 
        scanner.close();
        
    }
}

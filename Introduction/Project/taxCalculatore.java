package Project;
import java.util.*;

public class taxCalculatore {
    public static void main (String[] args){
        // compound interst calculator
        Scanner scanner = new Scanner(System.in);

        System.out.println("هذا البرنامج هو حاسبة الفائدة المركبة (Compound Interest Calculator).");
        System.out.println("وظيفته هي حساب المبلغ المالي الذي سنحصل عليه في المستقبل بعد استثمار مبلغ معين، مع إضافة الفائدة بشكل متكرر خلال مدة الاستثمار.");
        System.out.println("بمعنى آخر، لا يتم حساب الفائدة على رأس المال الأصلي فقط، بل يتم حسابها أيضاً على الفوائد التي تمت إضافتها سابقاً.");
        System.out.println("وهذا ما يسمى الفائدة المركبة.");  

        double principal;
        double rate;
        int timeCompounded;
        int years;
        double amount;

        System.out.print("Entre the principal amount : ");
        principal = scanner.nextDouble();

        System.out.print("Entre the interset rate (in %): ");
        rate = scanner.nextDouble() / 100;

        System.out.print("Entre the number of times compounded per year : ");
        timeCompounded = scanner.nextInt();

        System.out.print("Entre the nummber of years : ");
        years = scanner.nextInt();

        amount = principal  * Math.pow(1 + rate / timeCompounded , timeCompounded*years);
        System.out.println("the amount after " + years + " is : $ " + amount + "$");


        scanner.close();
    }
}

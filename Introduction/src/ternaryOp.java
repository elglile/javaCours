import  java.util.*;

public class ternaryOp {
    public  static  void  main(String[] args){
        // ternary Operature is shurtSyntaxe for if else condition
        // var = (cond) ? istrue : isfalse;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Entre your Score : ");
        int score = scanner.nextInt();

        String res = (score>= 51) ? "pass" : "Fail";

        System.out.println(res);


        System.out.print("Entre your Heur : ");
        int heur = scanner.nextInt();
        String res1 = (heur>= 13) ? heur+" pm" : heur+" am";
        System.out.println(res1);

        scanner.close();
    }
}

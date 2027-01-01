import java.util.*;

public class Substring {
    public  static void main(String[] args){
        
        // Substring : methode  use to export a part of string  using the indexs
        //      .Substring(start , end)
        // solu bach desplay part of the STring using teh indexs

        Scanner scanner = new Scanner(System.in);
        
        String email ;
        System.out.print("Entre your email ");
        email = scanner.nextLine();
        
        String username ;
        String domaine ;

        username = email.substring(0 , email.indexOf("@")); // select from 0 index to the last index befor @
        domaine = email.substring(email.indexOf("@")+1); // select after the @ index
        

        System.out.println( " the username of " +email+" is "+username+ " and the domaine is "+domaine);

        scanner.close();
    }
}

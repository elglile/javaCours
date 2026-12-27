import java.util.Scanner;

public class madLibsGame {
    public static void main(String[] args) {
        /*
         * Yesterday, I went to the stadium to watch a football match between **[Team* 1]** and **[Team 2]**.
         * 
         * The stadium was full of **[number]** crazy fans.
         * 
         * In the first half, **[Player Name]** scored an amazing goal using his **[body
         * part]**!
         * 
         * The goalkeeper was so **[adjective]** that he started **[verb ending in
         * -ing]**.
         * 
         * Suddenly, the referee showed a **[color]** card to **[Player Name]**.
         * 
         * In the last minute, **[Team 1]** scored **[number]** more goals!
         * 
         * The final score was **[number] - [number]**.
         * 
         * Everyone started shouting: "**[Funny Expression]!**"
         * 
         * It was the most **[adjective]** football match in history!
         */
        String Team1;
        String Team2;

        int FansNumber;
        String PlayerName1;
        String bodyPart;
        String adjective;
        String ver1;
        String cart1;
        String PlayerName2;
        int Number;
        int score1;
        int score2;
        String ExpressionMatch;

        Scanner scanner = new Scanner(System.in);

        System.out.print("entre the teams 1 name : ");
        Team1 = scanner.nextLine();

        System.out.print("entre teh etam 2 name : ");
        Team2 = scanner.nextLine();

        System.out.print("entre the crazy fans number : ");
        FansNumber = scanner.nextInt();
        scanner.nextLine();

        System.out.print("entre a player name : ");
        PlayerName1 = scanner.nextLine();

        System.out.print(" name a part of body : ");
        bodyPart = scanner.nextLine();

        System.out.print("entre a adjective : ");
        adjective = scanner.nextLine();

        System.out.print(" entre a verb ending in -ing : ");
        ver1 = scanner.nextLine();

        System.out.print(" entre a color of cart : ");
        cart1 = scanner.nextLine();

        System.out.print(" name a player : ");
        PlayerName2 = scanner.nextLine();

        System.out.print("entre a Number :");
        Number = scanner.nextInt();
        System.out.print("entre a score number :");
        score1 = scanner.nextInt();
        System.out.print("entre a score number :");
        score2 = scanner.nextInt();
        scanner.nextLine();
        System.out.print("entre a  Expression :");
        ExpressionMatch = scanner.nextLine();

        System.out.println( 
                " \n Yesterday, I went to the stadium to watch a football match between " + Team1 + " and " + Team2 + ".");
        System.out.println("The stadium was full of " + FansNumber + " crazy fans." + ".");
        System.out.println("In the first half, " + PlayerName1 + " scored an amazing goal using his " + bodyPart + "!");
        System.out.println("The goalkeeper was so " + adjective + " that he started " + ver1 + ".");
        System.out.println("Suddenly, the referee showed a " + cart1 + " card to " + PlayerName2 + ".");
        System.out.println("In the last minute, " + Team1 + " scored " + Number + " more goals!");
        System.out.println("The final score was " + score1 + " - " + score2 + ".");
        System.out.println("Everyone started shouting: " + ExpressionMatch + " !");
        System.out.println(" It was the most  " + adjective + " football match in history!");

        scanner.close();
    }
}

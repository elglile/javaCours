public class enSwitch {
    public static void main(String[] args) {
        String day = "df";



        switch (day) {
            case "Monday" ->  System.out.println("it is a week day");
            case "Tuesday" ->  System.out.println("it is a week day");
            case "Wednesday" ->  System.out.println("it is a week day");
            case "Tursday" ->  System.out.println("it is a week day");
            case "Friday" ->  System.out.println("it is a week day");
            case "Sarurday","Sanday" ->  System.out.println("it is a weekend");
            default  ->  System.out.println(day +"it is not a day");
        }
    }
}

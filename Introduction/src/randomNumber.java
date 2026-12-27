import  java.util.Random;
public class randomNumber {
    public static void main(String[] args) {
        
        Random random = new Random();
        // generale randem number betwen - bilain and + bilian
        int number = random.nextInt();
        // randem number betwin x and y the program will not return y
        double number1 = random.nextInt(1 , 10);
        // randem double number
        double number2 = random.nextDouble(1 , 2);
        System.out.println(number + "\n" + number1  + "\n" + number2);

        // randem boolen
        boolean isHeads = random.nextBoolean();
        if(isHeads){
        System.out.println("Heads");
        }else System.out.println("Tails");

    }
}

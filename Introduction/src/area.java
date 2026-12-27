import  java.util.Scanner;

public class area {
    public static void main(String[] args){
        // calculator a area of a rectengle : area = width * height
        // declare variable
        double width = 0;
        double height = 0;
        double area = 0;

        Scanner scanner = new Scanner(System.in);
        
        
        System.out.print("entre the width :");
        width = scanner.nextDouble();

        System.out.print("entre the height :");
        height = scanner.nextDouble();

        area = width * height;

        System.out.println("the area for width " + width + "and the height "+ height + " = " + area + "cm²");
    }
}

public class prontf {
    public static void main(String[] args) {
        /*
        printf() = methode used to format output
        structure = %[flags][width][.precision][spe-caractere] 
        flags like : +   : to desplay + or - for numbers  
                    ,   : desplay , after tree numbers like 300,00
                    (   : eany negative nbr will desplay like () -10 desplay (10)
                    space: make positive nbrs with space
        width : is how i wont to desplay numbers is like this

        .precision is nbrs adfter .

        spe-caractere is s, c, d, f, h

        */
        String name= "Ayoub";
        int age= 20;
        double dollar = 10.99;
        char Symbol = 'A';
        boolean is_Developer = true;
        /*
        s for string
        c for char
        d for int
        f for double
        b for boolean
        */
        System.out.printf("Hello %s \n", name); // s for string
        System.out.printf("name start with %c \n" , Symbol); // c for char
        System.out.printf("you are %d \n" , age); // d for int
        System.out.printf(" %.3f \n" , dollar); // f for double
        System.out.printf(" %b \n" , is_Developer); // b for boolean

        // tow value in same desplay
        System.out.printf("Hello my name is %s , l'm  %d \n", name, age); // s for string
        

        // flags  +   : to desplay + or - for numbers  
        System.out.printf("%+d \n %+d \n", 300 , -453);


        // flags ,   : desplay , after tree numbers like 300,007
        System.out.printf("%,d \n %,d \n", 300038 , -483653);


        // flags (   : eany negative nbr will desplay like () -10 desplay (10)
        System.out.printf("%(d \n %(d \n", 300038 , -483653);

        // flags (space): make positive nbrs with space
        System.out.printf("% d \n % d \n", 300038 , -483653);

        // width : is how i wont to desplay numbers is like this
        System.out.printf("%04d \n %04d \n", 8 , -12);
        System.out.printf("%4d \n %4d \n", 8 , -12); // without 0 desplay just spaces 
        System.out.printf("%-4d \n %-4d \n", 8 , -12); // make -4 desplay en revers with spaces

        // System.out.printf("%d \n %d \n", 300 , -453);

    }
}

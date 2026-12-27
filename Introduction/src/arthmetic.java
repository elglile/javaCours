public class arthmetic {
    public static void main(String[] args){
        // arethmetic operation
        int x = 10;
        int y = 8;
        int z ;
        int a = 1;
        a = a+1 ; // : a+=1 : a++
        a = a-1 ; // : a-=1 : a--

        // z = x+y;
        //  z= x-y;
        //  z= x*y;
        // z= x/y;
        // z= x%y; // ba9i l9ssma 

        x += y;
        x -= y;
        x /= y;
        x *= y;
        x %= y;
        System.out.println(x);

        // order operation [P - E - M - D - A - S] p is () , E is ² ³ , M is * , D is / , A is + and S is -
        double res = 3 + 4 * (7 - 5) / 2.4;
        System.out.print(res);
    }
}

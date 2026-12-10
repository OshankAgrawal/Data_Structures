import java.util.Scanner;

public class calculateGCD {
    public static int GCD(int divisor,int dividend){
        int rem=dividend%divisor;
        if(rem==0) return divisor;
        return GCD(rem,divisor);
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num1=obj.nextInt();
        int num2=obj.nextInt();
        System.out.println(GCD(num1, num2));
        obj.close();
    }
}

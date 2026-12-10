import java.util.Scanner;

public class factorial {
    public static int Factorial(int num){
        if(num==1){
            return 1;
        }
        return num*Factorial(num--);
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        if(num<0)
            System.out.println("Invalid Number...");
        else if(num==0)
            System.out.println("Factorial of 0 is "+1);
        else
            System.out.println("Factorial of "+num+" is:- "+Factorial(num));
        obj.close();
    }
}

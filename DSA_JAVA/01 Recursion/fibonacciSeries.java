import java.util.Scanner;

public class fibonacciSeries {
    public static int NthTerm(int num){
        if(num==0 || num==1){
            return num;
        }
        return NthTerm(num-1)+NthTerm(num-2);
    }
    public static void printFibonacci(int num1,int num2,int num){
        if(num==0){
            return;
        }
        System.out.print(num1+num2+" ");
        printFibonacci(num2, num1+num2, num-1);

    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        if(num<1)
            System.out.println("Invalid Number...");
        else if(num==1)
            System.out.println(1);
        else if(num==2)
            System.out.println(1+" "+1);
        else{
            int num1=1,num2=1;
            System.out.println("Fibonacci Series up to "+num+" terms:-");
            System.out.print(num1+" "+num2+" ");
            printFibonacci(num1,num2,num-2);
        }
        // Nth Term of the series
        System.out.println("\n"+num+" term of Fibonacci series is:- "+NthTerm(num));
        obj.close();
    }
}

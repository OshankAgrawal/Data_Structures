import java.util.Scanner;

public class naturalNumberSum {
    public static int sumOfN(int num){
        if(num==0){
            return 0;
        }
        return num+sumOfN(num-1);
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        System.out.println("Sum of First "+num+" natural number is "+sumOfN(num));
        obj.close();
    }
}
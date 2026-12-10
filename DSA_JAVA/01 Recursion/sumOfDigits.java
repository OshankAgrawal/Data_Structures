import java.util.Scanner;

public class sumOfDigits {
    public static int digitSum(int num){
        if(num==0){
            return 0;
        }
        return (num%10)+digitSum(num/10);
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        System.out.println("Sum of all digit is "+digitSum(num));
        obj.close();
    }
}

import java.util.Scanner;

public class reverseDigits {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        long num=obj.nextLong();
        System.out.println("Reverse Number is:-");
        System.out.println(Solution.revNum(num));
        obj.close();
    }
}
class Solution{
    public static long revNum(long num){
        long Num=0,rem;
        while(num!=0){
            rem=num%10;
            Num=Num*10+rem;
            num /= 10;
        }
        return Num;
    }
}
import java.util.Scanner;
public class GCD {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num1=obj.nextInt();
        int num2=obj.nextInt();
        Solution sc=new Solution();
        System.out.println(sc.gcd(num1, num2));
        obj.close();
    }
}
class Solution{
    int gcd(int a,int b){
        int divisor,dividend;
        if(a>b){
            divisor=b;
            dividend=a;
        } else if(b>a){
            divisor=a;
            dividend=b;
        }else{
            return a;
        }
        int rem=dividend%divisor;
        while(rem!=0){
            dividend=divisor;
            divisor=rem;
            rem=dividend%divisor;
        }
        return divisor;
    }
}
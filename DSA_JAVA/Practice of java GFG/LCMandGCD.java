import java.util.Scanner;

public class LCMandGCD {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        long a=obj.nextLong();
        long b=obj.nextLong();
        long ans[]=Solution.answer(a,b);
        System.out.println(ans[0]+" "+ans[1]);
        obj.close();
    }
}
class Solution{
    public static long[] answer(long a,long b){
        long LCM,dividend,divisor,GCD;
        if(a>b){
            dividend=a;
            divisor=b;
        }else{
            dividend=b;
            divisor=a;
        }
        long rem=dividend%divisor;
        while(rem != 0){
            dividend=divisor;
            divisor=rem;
            rem=dividend%divisor;
        }
        GCD=divisor;
        LCM=(a*b)/GCD;
        return new long[]{LCM,GCD};
    }
}
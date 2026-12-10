import java.util.Scanner;

public class closestNumber {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int t=obj.nextInt();
        while(t-->0){
            int n=obj.nextInt();
            int m=obj.nextInt();
            System.out.println(n+" "+m);
            System.out.println("Ans = "+Solution.number(n,m));
        }
    }
}
class Solution{
    static int number(int n,int m){
        // if(m==1){
        //     return n;
        // }
        // int rem=n%m;
        // System.out.println("rem = "+rem);
        // if(n<0){
        //     rem=rem*-1;
        //     if(rem>=m/2){
        //         return n-(m-rem);
        //     }
        //     return n+rem;
        // }
        // if(rem>=m/2){
        //     return n+(m-rem);
        // }
        // return n-rem;

        int quo=n/m;
        int diff1=n-m*quo;
        int diff2=(n-m*(quo+1))*-1;
        if(diff1>diff2){
            return m*(quo+1);
        }
        return m*quo;
    }
}

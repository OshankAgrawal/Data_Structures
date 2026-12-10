import java.util.Scanner;

public class countNumberOfRounds {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int t=obj.nextInt();
        while(t-->0){
            int a=obj.nextInt();
            int b=obj.nextInt();
            System.out.println("Ans is "+Solution2.rounds(a, b));
        }
    }
}
class Solution{
    public static int rounds(int a,int b){
        if(a==b){
            return 0;
        }else if(a<b){
            return 0;
        }
        int count=0;
        long n=factorial(a, b);
        int x=2;
        while(n!=1){
            while(n%x==0){
                count++;
                n=n/x;
            }
            x++;
        }
        return count;
    }
    public static long factorial(int a,int b){
        long fact=1;
        for(int i=a;i>b;i--){
            fact *= i;
        }
        return fact;
    }
}
class Solution2{
    public static int rounds(int a, int b) {
        // Step 1: Calculate (a! / b!) as the product of integers from (b+1) to a
        long N = 1;
        for (int i = b + 1; i <= a; i++) {
            N *= i;
        }

        // Step 2: Count the number of moves
        int moves = 0;
        for (int x = 2; x * x <= N; x++) {
            while (N % x == 0) {
                moves++;
                N /= x;
            }
        }

        // If any prime factor larger than sqrt(N) remains, it counts as one move
        if (N > 1) {
            moves++;
        }

        return moves;
    }
}
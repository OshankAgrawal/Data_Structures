import java.util.Scanner;

public class luckyNumber {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int t=obj.nextInt();
        while(t-->0){
            int num=obj.nextInt();
            System.out.println(SoultionLuckyNumber.isValid(num));
        }
        obj.close();
    }
}
class SoultionLuckyNumber{
    public static boolean isValid(int n){
        return isLucky(n,2);
    }
    public static boolean isLucky(int N,int step){
        // Base case: If N is smaller than step, it's lucky
        if (N < step) {
            return true;
        }
        // If N is divisible by step, it's not lucky
        if (N % step == 0) {
            return false;
        }
        // Update N's position in the reduced sequence
        N = N - (N / step);
        // Recursively check for the next step
        return isLucky(N, step + 1);
    }
}

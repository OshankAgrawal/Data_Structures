import java.util.ArrayList;
import java.util.Scanner;

public class countPrimeSubsequences {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        String arr[]=str.split(",");
        int nums[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            nums[i]=Integer.parseInt(arr[i].trim());
        }
        System.out.println(SolutionSubsequences.countSubsequences(nums));
    }
}
class SolutionSubsequences{
    public static int countSubsequences(int arr[]){
        int MOD=1000000007;
        int n=arr.length;
        int count=0;
        int totalsequence=(1<<n);
        for(int mark=1;mark<totalsequence;mark++){
            long prod=1;
            for(int i=0;i<n;i++){
                if((mark&(1<<i))!=0){
                    prod*=arr[i];
                    if(prod>=MOD){
                        prod %= MOD;
                    }
                }
            }
            if(checkBuautifulNess((int)prod)){
                count =(count+1)%MOD;
            }
        }
        return count;
    }
    public static boolean checkBuautifulNess(int num){
        if (num == 1) return false;
        if (checkPrimeOrNot(num)) return true;
        int temp = num;
        for (int p = 2; p * p <= num; p++) {
            if (temp % p == 0) {
                if (!checkPrimeOrNot(p)) return false;
                while (temp % p == 0) {
                    temp /= p;
                }
            }
        }
        return temp == 1 || checkPrimeOrNot(temp);
    }
    private static boolean checkPrimeOrNot(int num) {
        if (num < 2) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}
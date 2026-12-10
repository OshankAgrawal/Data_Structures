import java.util.Scanner;

public class sumOfDigits {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int N=obj.nextInt();
        Solution sc=new Solution();
        int ans=sc.answer(N);
        System.out.println(ans);
        obj.close();
    }
}
class Solution{
    int answer(int N) {
        int sum=0;
        while(N!=0){
            sum=sum+N%10;
            N=N/10;            
        }
        return sum;
    }
}
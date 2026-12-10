import java.util.Scanner;

public class extendedEuclideanAlgorithm {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int a=obj.nextInt();
        int b=obj.nextInt();
        int arr[]=Solution.answer(a, b);
        System.out.println(arr[0]+" "+arr[1]+" "+arr[2]);
    }
}
class Solution{
    public static int[] answer(int a,int b){
        int ans[]=new int[3];
        int n=GCD(a, b);
        ans[0]=n;
        int x=-10;
        while(a*x <= n){
            System.out.println(x);
            if((n-a*x)%b==0){
                ans[2]=(n-a*x)/b;
                ans[1]=x;
                break;
            }
            x++;
        }
        if(a*x > n){
            ans[1]=ans[2]=-1;
        }
        return ans;
    }
    public static int GCD(int x,int y){
        int dividend,divisor;
        if(x>y){
            dividend=x;
            divisor=y;
        }else{
            dividend=y;
            divisor=x;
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
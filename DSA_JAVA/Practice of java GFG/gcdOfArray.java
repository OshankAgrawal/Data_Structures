import java.util.Scanner;

public class gcdOfArray {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int array[]=new int[size];
        for(int i=0;i<size;i++){
            array[i]=obj.nextInt();
        }
        System.out.println(Solution.answer(size, array));
        obj.close();
    }
}
class Solution{
    public static int answer(int n,int arr[]){
        int temp=arr[0];
        for(int i=1;i<n;i++){
            temp=GCD(temp, arr[i]);
        }
        return temp;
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
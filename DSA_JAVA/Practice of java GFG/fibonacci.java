import java.util.Scanner;
public class fibonacci {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        Solution sc=new Solution();
        long array[]=new long[num];
        array=sc.answer(num);
        for(int i=0;i<num;i++){
            System.out.print(array[i]+" ");
        }
        obj.close();
    }
}
class Solution {
    long[] answer(int n){
        long arr[]=new long[n];
        if(n==1){
            arr[0]=1;
        } else if(n==2){
            arr[0]=1;
            arr[1]=1;
        } else{
            arr[0]=1;
            arr[1]=1;
            for(int i=2;i<n;i++){
                arr[i]=arr[i-1]+arr[i-2];
            }
        }
        return arr;
    }
}
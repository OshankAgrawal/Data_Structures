import java.util.*;
public class mean {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int array[]=new int[size];
        for(int i=0;i<size;i++){
            array[i]=obj.nextInt();
        }
        Solution sc=new Solution();
        System.out.println(sc.findMedian(size,array));
        obj.close();
    }
}
class Solution{
    int findMedian(int N, int arr[]){
        int sum=0,mean;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        mean=sum/N;
        return mean;
    }
}
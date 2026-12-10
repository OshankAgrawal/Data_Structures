import java.util.*;

public class minSum {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int arr1[]=new int[size];
        int arr2[]=new int[size];
        for(int i=0;i<size;i++){
            arr1[i]=obj.nextInt();
        }
        for(int i=0;i<size;i++){
            arr2[i]=obj.nextInt();
        }
        Solution sc=new Solution();
        System.out.println(sc.answer(arr1, arr2));
        obj.close();
    }
}
class Solution{
    public int answer(int[] arr1, int[] arr2){
        int min1=Integer.MAX_VALUE,min2=Integer.MAX_VALUE,indx1=0,indx2=0;
        for(int i=0;i<arr1.length;i++){
            if(min1>arr1[i]){
                min1=arr1[i];
                indx1=i;
            }
            if(min2>arr2[i]){
                min2=arr2[i];
                indx2=i;
            }
        }
        int sum1=0,sum2=0;
        if(indx1==indx2){
            int array1[]=new int[arr1.length];
            int array2[]=new int[arr1.length];
            array1=arr1;
            array2=arr2;
            Arrays.sort(arr1);
            Arrays.sort(arr2);
            sum1=array1[0]+array2[1];
            sum2=array1[1]+array2[0];
            if(sum1>sum2){
                return sum2;
            } else{
                return sum1;
            }
        }
        return arr1[indx1]+arr2[indx2];
    }
}
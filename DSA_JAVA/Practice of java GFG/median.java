import java.util.*;
public class median {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int array[]=new int[size];
        for(int i=0;i<size;i++){
            array[i]=obj.nextInt();
        }
        Solution sc=new Solution();
        System.out.println(sc.findMedian(array));
        obj.close();
    }
}
class Solution{
    int findMedian(int arr[]){
        Arrays.sort(arr);
        int size=arr.length;
        if(size%2==0){
            return (arr[(size/2)-1]+arr[(size/2)])/2;
        } else{
            return arr[size/2];
        }
    }
}
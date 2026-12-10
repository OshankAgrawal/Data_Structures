import java.util.Scanner;
public class rotateArraybyOne {
    public static void main(String[] args){
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=obj.nextInt();
        }
        Solution sc=new Solution();
        sc.rotate(arr);
        obj.close();
    }
}
class Solution{
    void rotate(int arr[]){
        int temp=arr[arr.length-1];
        for(int i=arr.length-1;i>0;i--){
            arr[i]=arr[i-1];
        }
        arr[0]=temp;
        System.out.print("[");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        } System.out.print("]");
    }
}
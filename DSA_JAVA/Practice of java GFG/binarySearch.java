import java.util.Arrays;
import java.util.Scanner;

public class binarySearch {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        String inputArray[]=input.split(" ");
        int array[]=new int[inputArray.length];
        for(int i=0;i<inputArray.length;i++){
            array[i]=Integer.parseInt(inputArray[i]);
        }
        int target=obj.nextInt();
        Arrays.sort(array);
        System.out.println(Solution.search(array, target));
        obj.close();
    }
}
class Solution{
    public static int search(int arr[],int target){
        int high=arr.length-1;
        int low=0;
        return check(low, high, target, arr);
    }
    public static int check(int low,int high,int target,int arr[]){
        if(high >= low){
            int mid=(high+low)/2;
            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]>target){
                return check(low, mid-1, target, arr);
            }else{
                return check(mid+1, high, target, arr);
            }
        }else{
            return -1;
        }

    }
}
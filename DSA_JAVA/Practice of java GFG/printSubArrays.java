import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class printSubArrays {
    // Java code to print all possible subarrays for given array
    // using recursion    
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        String strArray[]=str.split(",");
        int nums[]=new int[strArray.length];
        for(int i=0;i<strArray.length;i++){
            nums[i]=Integer.parseInt(strArray[i]);
        }
        // solutionSubArray.printSubArrays(nums, 0, 0);
        ArrayList<ArrayList<Integer>> ans=Solution.getSubArrays(nums);
        System.out.println(ans);
    }
}
class solutionSubArray{

    // Recursive function to print all possible subarrays
    // for given array
    public static void printSubArrays(int[] arr, int start, int end){ 
        // Stop if we have reached the end of the array
        if (end == arr.length)
            return;
        // Increment the end point and start from 0
        else if (start > end)
            printSubArrays(arr, 0, end + 1);
        // Print the subarray and increment the starting
        // point
        else{
            System.out.print("[");
            for (int i = start; i < end; i++)
                System.out.print(arr[i] + ", ");
            System.out.println(arr[end] + "]");
            printSubArrays(arr, start + 1, end);
        }
        return;
    }
}
class Solution {
    public static ArrayList<ArrayList<Integer>> getSubArrays(int[] arr) {
        // code here
        int size=arr.length;
        // List<Integer> array=new ArrayList<>();
        ArrayList<ArrayList<Integer>> mat=new ArrayList<>();
        // for(int num:arr) array.add(num);
        for(int i=0;i<size;i++){
            for(int j=i;j<size;j++){
                ArrayList<Integer> row=new ArrayList<>();
                for(int k=i;k<=j;k++) row.add(arr[k]);
                mat.add(row);
            }
        }
        return mat;
    }
}
// class solutionGetSubArrays{
//     public static ArrayList<ArrayList<Integer>> getSubArrays(int arr[]){
//         ArrayList<ArrayList<Integer>> mat=new ArrayList<>();
        
//     }

//     public static ArrayList<Integer> subArray(int arr[],int start,int end){
//         ArrayList<Integer> list=new ArrayList<>();
//         if(end==arr.length) return list;
//         else if(start>end) list=subArray(arr, start, end+1);
//         else{
//             for(int i=start;i<end;i++){
//                 list.add(arr[i]);
//             }
//             return list;
//         }
//         return list;
//     }
// }
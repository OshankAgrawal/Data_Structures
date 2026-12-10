// import java.util.*;
// public class minAnd2ndMin {
//     public static void main(String[] args) {
//         Scanner obj=new Scanner(System.in);
//         int size=obj.nextInt();
//         int arr[]=new int[size];
//         for(int i=0;i<size;i++){
//             arr[i]=obj.nextInt();
//         }
//         Solution sc=new Solution();
//         int[] result=sc.answer(arr);
//         System.out.println(result[0]+" "+result[1]);
//     }
// }
// class Solution{
//     public int[] answer(int arr[]){
//         Arrays.sort(arr);
//         int array[]=new int[2];
//         array[0]=arr[0];
//         for(int i=0;i<arr.length-1;i++){
//             if(arr[i]!=arr[i+1]){
//                 array[1]=arr[i+1];
//                 break;
//             }else{
//                 if(arr[i+1]==array[0]){
//                     array[1]=arr[i+1];
//                 }
//             }
//         }
//         int array1[]=new int[1];
//         if(array[0]==array[1]){
//             array1[0]=-1;
//             return array1;
//         }
//         return array;
//     }
// }


import java.util.*;
public class minAnd2ndMin {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int size = obj.nextInt();
        int arr[] = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = obj.nextInt();
        }

        Solution sc = new Solution();
        int[] result = sc.answer(arr);
        System.out.println(result[0] + " " + result[1]);
        obj.close();
    }
}
class Solution {
    public int[] answer(int arr[]) {
        Arrays.sort(arr); // Sort the array in ascending order

        int[] result = new int[2]; // Create an array to store min and second min elements

        result[0] = arr[0]; // Initialize the first minimum element

        // Find the second minimum element (if it exists)
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > result[0]) { // Check if current element is greater than first minimum
                result[1] = arr[i];
                break;
            }
        }

        // Check if all elements are equal (no second minimum)
        if (result[1] == 0 || result[0] == result[1]) {
            result[0] = -1; // Set both elements to -1 to indicate no second minimum
            result[1] = -1;
        }

        return result;
    }
}

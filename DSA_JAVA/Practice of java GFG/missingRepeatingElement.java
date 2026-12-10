
// import java.util.Scanner;

// public class missingRepeatingElement {
//     public static void main(String[] args) {
//         Scanner obj=new Scanner(System.in);
//         String input=obj.nextLine();
//         String inputArray[]=input.split(" ");
//         int arr[]=new int[inputArray.length];
//         for(int i=0;i<inputArray.length;i++){
//             arr[i]=Integer.parseInt(inputArray[i]);
//         }
//         int ans[]=new Solution().answer(arr);
//         System.out.print(ans[0]+" "+ans[1]);
//     }
// }
// class Solution{
//     int[] answer(int arr[]){
//         int array[]=new int[2];
//         int miss=findMissing(arr);
//         int rep=findRepeating(arr);
//         array[1]=miss+rep;
//         array[0]=rep;
//         return array;
//     }
//     public static int findMissing(int arr[]){
//         int n=arr.length;
//         int total=n*(n+1)/2;
//         for(int i=0;i<n;i++){
//             total=total-arr[i];
//         }
//         return total;
//     }
//     public static int findRepeating(int[] arr) {
//         // // Phase 1: Detect the cycle using slow and fast pointers
//         // int slow = arr[0];
//         // int fast = arr[0];
//         // do {
//         //     slow = arr[slow];
//         //     fast = arr[arr[fast]];
//         // } while (slow != fast);
//         // // Phase 2: Find the start of the cycle
//         // slow = arr[0];
//         // while (slow != fast) {
//         //     slow = arr[slow];
//         //     fast = arr[fast];
//         // }
//         // return slow; // The repeating element

//         for (int i = 0; i < arr.length; i++) {
//             int absVal = Math.abs(arr[i]);

//             // Check if the element at the index absVal-1 is already negative
//             if (arr[absVal - 1] < 0) {
//                 return absVal;  // This means the element has been seen before
//             }

//             // Mark the element as visited by making the value negative
//             arr[absVal - 1] = -arr[absVal - 1];
//         }
//         return -1;  // No repeating element found
//     }
// }

import java.util.Scanner;

public class missingRepeatingElement {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String input = obj.nextLine();
        String inputArray[] = input.split(" ");
        int arr[] = new int[inputArray.length];
        for (int i = 0; i < inputArray.length; i++) {
            arr[i] = Integer.parseInt(inputArray[i]);
        }
        int ans[] = new Solution().findMissingRepeating(arr);
        System.out.println("Repeating: " + ans[0] + ", Missing: " + ans[1]);
        obj.close();
    }
}

class Solution {
    public int[] findMissingRepeating(int[] arr) {
        int n = arr.length;
        
        // Calculating expected sum and sum of squares
        long expectedSum = (long)n * (n + 1) / 2;
        long expectedSumSquares = (long)n * (n + 1) * (2 * n + 1) / 6;
        
        // Actual sum and sum of squares from the array
        long actualSum = 0, actualSumSquares = 0;
        for (int i = 0; i < n; i++) {
            actualSum += arr[i];
            actualSumSquares += (long) arr[i] * arr[i];
        }
        
        // Equations: a - b = (expectedSum - actualSum), and a^2 - b^2 = (expectedSumSquares - actualSumSquares)
        long diffSum = expectedSum - actualSum;  // a - b
        long diffSumSquares = expectedSumSquares - actualSumSquares;  // a^2 - b^2
        
        // Solving a + b = (diffSumSquares / diffSum)
        long sumOfMissingAndRepeating = diffSumSquares / diffSum;
        
        // Now we have a - b and a + b, we can solve for a and b
        int missing = (int) ((diffSum + sumOfMissingAndRepeating) / 2);
        int repeating = (int) (sumOfMissingAndRepeating - missing);
        
        return new int[] { repeating, missing };
    }
}
// Steps to Solve:
// 1.	Sum of the first n natural numbers: The sum of numbers from 1 to n is:
// Sn=n*(n+1)/2
// Sum of squares of the first n natural numbers: The sum of squares is:
// Ssquares=n*(n+1) *(2*n+1)/6
// 2.	Using the given array: Let’s denote:
// o	Sarr as the sum of elements in the array.
// o	Sarr_squares as the sum of squares of the elements in the array.
// 3.	Equations:
// o	The difference between the expected sum and the array sum will give:
//  a−b=Sn−Sarr
// o	The difference between the expected sum of squares and the array sum of squares will give: 
// a2−b2=Ssquares−Sarr_squares
// o	We can factor equation (2): 
// (a−b) (a+b) =Ssquares−Sarr_squares

// Using a−b from equation (1), we can solve for a+b


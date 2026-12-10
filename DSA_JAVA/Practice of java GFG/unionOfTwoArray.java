import java.util.*;
class unionOfTwoArray{
    public static void main(String []argh)    {
        Scanner sc = new Scanner(System.in);
        int t1=sc.nextInt();
        int arr1[]=new int[t1];
        for(int i=0;i<t1;i++){
            arr1[i]=sc.nextInt();
        }
        System.out.println("First Array....");
        for(int i=0;i<t1;i++){
            System.out.print(arr1[i]+" ");
        }
        System.out.println();
        int t2=sc.nextInt();
        int arr2[]=new int[t2];
        for(int i=0;i<t2;i++){
            arr2[i]=sc.nextInt();
        }
        System.out.println("Second Array....");
        for(int i=0;i<t2;i++){
            System.out.print(arr2[i]+" ");
        }
        int count=0;
        boolean flag3=false;
        for(int i=0;i<arr1.length;i++){
            if(arr1[i]==0){
               flag3=true; 
            }
        }
        for(int i=0;i<arr2.length;i++){
            if(arr2[i]==0){
               flag3=true; 
            }
        }
        if(flag3){
            count++;
        }
        System.out.println();
        int array[]=new int[arr1.length+arr2.length];
        array[0]=arr1[0];
        for(int i=1;i<arr1.length;i++){
            boolean flag1=true;
            for(int j=0;j<arr1.length;j++){
                if(arr1[i]==array[j]){
                    flag1=false;
                    break;
                }
            }
            if(flag1){
                array[i]=arr1[i];
            }
        }
        
        
        for(int i=arr1.length;i<arr1.length+arr2.length;i++){
            for(int j=0;j<arr2.length;j++){
                boolean flag2=true;
                for(int k=0;k<array.length;k++){
                    if(arr2[j]==array[k]){
                        flag2=false;
                        break;
                    }
                }
                if(flag2){
                    array[i]=arr2[j];
                    break;
                }
            }
        }
        System.out.println("Union Array....");
        for(int i=0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
        System.out.println();
       
        for(int i=0;i<array.length;i++){
            if(array[i]!=0){
                count++;
            }
        }
        System.out.println("Diffrent element...."+count);
        sc.close();
    }
}

// Time complexity of this code is 
// Input reading: O(t1 + t2)
// Zero checking: O(t1 + t2)
// Union operation for arr1: O(t1^2)
// Union operation for arr2: O(t1 * t2 + t2^2)
// Counting non-zero elements: O(t1 + t2)
// Thus, the overall time complexity is:
// O(t1^2 + t1*t2 + t2^2)
// In the worst case, the time complexity will be dominated by
// the largest term, which is O(max(t1^2, t1 * t2, t2^2)).

// Alternate solution of it:


// import java.util.*;
// class Solution {
//     public static void main(String[] argh) {
//         Scanner sc = new Scanner(System.in);
        
//         // Input first array
//         int t1 = sc.nextInt();
//         int arr1[] = new int[t1];
//         for (int i = 0; i < t1; i++) {
//             arr1[i] = sc.nextInt();
//         }
//         System.out.println("First Array....");
//         for (int i = 0; i < t1; i++) {
//             System.out.print(arr1[i] + " ");
//         }
//         System.out.println();
        
//         // Input second array
//         int t2 = sc.nextInt();
//         int arr2[] = new int[t2];
//         for (int i = 0; i < t2; i++) {
//             arr2[i] = sc.nextInt();
//         }
//         System.out.println("Second Array....");
//         for (int i = 0; i < t2; i++) {
//             System.out.print(arr2[i] + " ");
//         }
//         System.out.println();
        
//         // Use HashSet to store the union of two arrays
//         Set<Integer> set = new HashSet<>();
//         boolean flag3 = false;
        
//         // Add elements from first array to the set and check for 0
//         for (int i = 0; i < t1; i++) {
//             set.add(arr1[i]);
//             if (arr1[i] == 0) {
//                 flag3 = true;
//             }
//         }
        
//         // Add elements from second array to the set and check for 0
//         for (int i = 0; i < t2; i++) {
//             set.add(arr2[i]);
//             if (arr2[i] == 0) {
//                 flag3 = true;
//             }
//         }
        
//         // Print the union array
//         System.out.println("Union Array....");
//         for (int num : set) {
//             System.out.print(num + " ");
//         }
//         System.out.println();
        
//         // Count non-zero elements in the set
//         int count = 0;
//         for (int num : set) {
//             if (num != 0) {
//                 count++;
//             }
//         }
        
//         // If there was a 0 in the arrays, increment count by 1 (for 0)
//         if (flag3) {
//             count++;
//         }
        
//         System.out.println("Different elements...." + count);
//         sc.close();
//     }
// }

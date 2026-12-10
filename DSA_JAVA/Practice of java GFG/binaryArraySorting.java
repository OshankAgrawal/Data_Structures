import java.util.Scanner;

public class binaryArraySorting {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int array[]=new int[size];
        for(int i=0;i<size;i++){
            array[i]=obj.nextInt();
        }
        int arr[]= new Solution().answer(array,size);
        for(int num : arr){
            System.out.print(num+" ");
        }
        obj.close();
    }
}
class Solution{
    public int[] answer(int arr[],int n){
        int i=0,j=0;
        for (i = 0; i < n; i++) {
            if (arr[i] == 0) {
                int temp = arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
                j++;
            }
        }
        return arr;
    }
}
class Solution2 {
    public int[] answer(int arr[], int n) {
        int j = 0;  // Pointer to place the next 0
        // Move all 0s to the front
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                arr[j] = 0;
                j++;
            }
        }
        // Fill the remaining part of the array with 1s
        for (int i = j; i < n; i++) {
            arr[i] = 1;
        }
        return arr;
    }
}
class Solution3 {
    public int[] answer(int arr[], int n) {
        int j = 0; // Pointer for the position of the next 0
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0 && i != j) {
                // Only swap when i and j are different
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                j++;
            } else if (arr[i] == 0) {
                // If i == j and arr[i] is 0, just move j forward
                j++;
            }
        }
        return arr;
    }
}
class Solution4 {
    public int[] answer(int arr[], int n) {
        int low = 0;  // Pointer to keep track of position to place 0's

        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                // Swap arr[i] with arr[low] and increment low
                if (i != low) {
                    int temp = arr[low];
                    arr[low] = arr[i];
                    arr[i] = temp;
                }
                low++;  // Move low pointer to the next position
            }
        }

        return arr;
    }
}

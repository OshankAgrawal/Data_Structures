import java.util.Scanner;

public class arrangingThearray {

    public static void Rearrange(int a[], int n) {
        // Your code goes here
        // Time complexity -> O(n)
        // Space complexity -> O(n)

        int arr[] = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] < 0) {
                arr[j++] = a[i];
            }
        }
        for (int i = 0; i < n; i++) {
            if (a[i] >= 0) {
                arr[j++] = a[i];
            }
        }

        for (int i = 0; i < n; i++) {
            a[i] = arr[i];
        }

    }

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        int size = obj.nextInt();

        int arr[] = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = obj.nextInt();
        }

        System.out.println("Original array");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println("\nRearranged array");

        Rearrange(arr, size);
        for (int num : arr) {
            System.out.print(num + " ");
        }
        
        obj.close();
    }
}

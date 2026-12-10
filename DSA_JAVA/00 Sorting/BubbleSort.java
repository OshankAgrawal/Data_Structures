public class BubbleSort {
    public static void main(String[] args) {
        int arr[] = { -38, 1, -1, 5, 40, -7, 2, 32, 0 };

        System.out.println("Print original array");
        printArray(arr);

        bubbleSortAsc(arr);
        System.out.println("Print sorted array in ascending order");
        printArray(arr);

        bubbleSortdesc(arr);
        System.out.println("Print soretd array in descinding order");
        printArray(arr);
    }

    // Bubble sort function.
    // Which sort the items in the ascending order
    static void bubbleSortAsc(int arr[]) {
        int size = arr.length;
        boolean swapped;

        // Run the steps in the n-1 times
        for (int i = 0; i < size; i++) {
            swapped = false;

            // For each step, max item will come at last respective index
            for (int j = 1; j < size - i; j++) {

                // Swap items if the current item is smaller than the previous item
                if (arr[j] < arr[j - 1]) {
                    swap(arr, j - 1, j);
                    swapped = true;
                }
            }

            // if you did not swap for a particular value of i, it means the array is sorted
            // hence stop the program
            if (!swapped) {
                break;
            }
        }
    }

    // Swaping function
    static void swap(int arr[], int idx1, int idx2) {
        int temp = arr[idx1];
        arr[idx1] = arr[idx2];
        arr[idx2] = temp;
    }

    // Bubble sort function.
    // Which sort the items in the ascending order
    static void bubbleSortdesc(int arr[]) {
        int size = arr.length;
        boolean swapped;

        // Run the steps in the n-1 times
        for (int i = 0; i < size; i++) {
            swapped = false;

            // For each step, max item will come at last respective index
            for (int j = 1; j < size - i; j++) {

                // Swap items if the current item is smaller than the previous item
                if (arr[j] > arr[j - 1]) {
                    swap(arr, j - 1, j);
                    swapped = true;
                }
            }

            // if you did not swap for a particular value of i, it means the array is sorted
            // hence stop the program
            if (!swapped) {
                break;
            }
        }
    }

    // Printing array function
    static void printArray(int arr[]) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
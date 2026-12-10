public class arrayTraversal {
    static int i=0;
    public static void printArray(int arr[]){
        if(i==arr.length) return;
        System.out.print(arr[i]+" ");
        i++;
        printArray(arr);
    }
    public static void printArrayFrom(int arr[],int i){
        if(i==arr.length) return;
        System.out.print(arr[i]+" ");
        printArrayFrom(arr, i+1);
    }
    public static void main(String[] args) {
        int arr[]={12,5,6,61,19,26,48,21,51,5,25};
        printArray(arr);
        System.out.println();
        printArrayFrom(arr,5);
    }
}

public class maximumArray {
    static int i=0,max=Integer.MIN_VALUE;
    public static void maximum(int arr[]){
        if(i==arr.length) return;
        if(max<=arr[i]) max=arr[i];
        i++;
        maximum(arr);
    }
    public static int maxEle(int arr[],int i){
        if(i==arr.length) return Integer.MIN_VALUE;
        return Math.max(arr[i], maxEle(arr, ++i));
    }
    public static void main(String[] args) {
        int arr[]={12,5,6,61,19,26,48,21,51,5,25,100};
        maximum(arr);
        System.out.println("Maximum element:- "+max);
        System.out.println("Maximum element:- "+maxEle(arr, 0));
    }
}

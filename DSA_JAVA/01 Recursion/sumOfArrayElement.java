public class sumOfArrayElement {
    public static int sumEle(int arr[],int i){
        if(i==arr.length) return 0;
        return arr[i]+sumEle(arr, ++i);
    }
    public static void main(String[] args) {
        int arr[]={12,5,6,61,19,26,48,21,51,5,25,100};
        System.out.println(sumEle(arr, 0));
    }
}

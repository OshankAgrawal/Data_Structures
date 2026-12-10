public class linearSearch {
    static int i=0;
    public static int search(int arr[],int target){
        if(target==arr[i%arr.length]) return i;
        if(i==arr.length) return -1;
        i++;
        return search(arr, target);
    }
    public static int searchEle(int arr[],int target,int i){
        if(i==arr.length) return -1;
        if(target==arr[i]) return i;
        return searchEle(arr, target, ++i);
    }
    public static void main(String[] args) {
        int arr[]={12,5,6,61,19,26,48,21,51,5,25,100};
        int target=10;
        System.out.println(search(arr, target));
        System.out.println(searchEle(arr, target, 0));
    }
}

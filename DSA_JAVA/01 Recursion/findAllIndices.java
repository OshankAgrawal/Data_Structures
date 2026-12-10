import java.util.ArrayList;

public class findAllIndices {
    static ArrayList<Integer> list=new ArrayList<>();
    static int i=0,j=0;
    public static ArrayList<Integer> findAllIdx(int arr[],int target){
        if(i==arr.length){
            if(list.isEmpty()){
                list.add(-1);
            }
            return list;
        }
        if(arr[i]==target) list.add(i);
        i++;
        findAllIdx(arr, target);
        return list;
    }
    public static void printAllIdx(int arr[],int target){
        if(j==arr.length){
            //System.out.println(-1);
            return;
        }
        if(arr[j]==target) System.out.print(j+" ");
        j++;
        printAllIdx(arr, target);
    }
    public static void main(String[] args) {
        int arr[]={12,5,6,61,19,26,48,12,51,5,25,100};
        int target=121;
        System.out.println(findAllIdx(arr, target));
        printAllIdx(arr, target);
    }
}

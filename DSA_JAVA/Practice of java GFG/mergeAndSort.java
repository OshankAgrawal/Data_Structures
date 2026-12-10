import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Scanner;

public class mergeAndSort {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input1=obj.nextLine();
        String inputArray1[]=input1.split(" ");
        int array1[]=new int[inputArray1.length];
        for(int i=0;i<inputArray1.length;i++){
            array1[i]=Integer.parseInt(inputArray1[i]);
        }
        String input2=obj.nextLine();
        String inputArray2[]=input2.split(" ");
        int array2[]=new int[inputArray2.length];
        for(int i=0;i<inputArray2.length;i++){
            array2[i]=Integer.parseInt(inputArray2[i]);
        }
        Solution sc=new Solution();
        int ans[]=sc.mergeNsort(array1, array2);
        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]+" ");
        }
        obj.close();
    }
}
class Solution{
    public int[] mergeNsort(int arr[],int brr[]){
        HashSet<Integer> set=new HashSet<>();
        for(int num:arr){
            set.add(num);
        }
        for(int num:brr){
            set.add(num);
        }
        ArrayList<Integer> list=new ArrayList<>(set);
        Collections.sort(list);
        int ans[]=new int[list.size()];
        for(int i=0;i<list.size();i++){
            ans[i]=list.get(i);
        }
        return ans;
    }
}
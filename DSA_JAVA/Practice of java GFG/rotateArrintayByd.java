import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class rotateArrintayByd {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        String inputArray[]=input.split(" ");
        int arr[]=new int[inputArray.length];
        for(int i=0;i<inputArray.length;i++){
            arr[i]=Integer.parseInt(inputArray[i]);
        }
        int d=obj.nextInt();
        Solution.rotateAyyary(arr, d);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        obj.close();
    }
}
class Solution{
    public static void rotateAyyary(int arr[],int d){
        ArrayList<Integer> list=new ArrayList<>();
        for(int num : arr){
            list.add(num);
        }
        ArrayList<Integer> list2=new ArrayList<>();
        List<Integer> rotateElement=list.subList(0, d);
        List<Integer> remainingList=list.subList(d, list.size());
        list2.addAll(remainingList);
        list2.addAll(rotateElement);
        for(int i=0;i<list2.size();i++){
            arr[i]=list2.get(i);
        }
    }
}
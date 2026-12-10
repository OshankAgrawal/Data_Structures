import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class arrayLeaders {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        String inputArray[]=input.split(" ");
        int array[]=new int[inputArray.length];
        for(int i=0;i<inputArray.length;i++){
            array[i]=Integer.parseInt(inputArray[i]);
        }
        System.out.println(Solution.leaders(array));
        obj.close();
    }
}
class Solution{
    public static ArrayList<Integer> leaders(int arr[]){
        ArrayList<Integer> list=new ArrayList<>();
        int maxFromRight=arr[arr.length-1];
        list.add(maxFromRight);
        for(int i=arr.length-2;i>=0;i--){
            if(arr[i]>=maxFromRight){
                maxFromRight=arr[i];
                list.add(maxFromRight);
            }
        }
        Collections.reverse(list);
        return list;
    }
}
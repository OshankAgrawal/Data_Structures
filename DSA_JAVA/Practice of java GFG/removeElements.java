import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class removeElements{
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        String inputArray[]=input.split(" ");
        int arr[]=new int[inputArray.length];
        for(int i=0;i<inputArray.length;i++){
            arr[i]=Integer.parseInt(inputArray[i]);
        }
        System.out.println(Solution2.leftElement(arr));
        obj.close();
    }
}
class Solution{
    public static int leftElement(int arr[]){
        ArrayList<Integer> list=new ArrayList<>();
        for(int num : arr){
            list.add(num);
        }
        boolean flag=true;
        while(list.size()!=1){
            if(flag){
                int max=Collections.max(list);
                list.remove(Integer.valueOf(max));
                flag = !flag;
            }else{
                int min=Collections.min(list);
                list.remove(Integer.valueOf(min));
                flag = !flag;
            }
        }
        return list.get(0);
    }
}
class Solution2{
    public static int leftElement(int arr[]){
        int size=arr.length,ans=0;
        Arrays.sort(arr);;
        if(size%2 != 0){
            ans=arr[size/2];
        }else{
            ans=arr[(size/2)-1];
        }
        return ans;
    }
}
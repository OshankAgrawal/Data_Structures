import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class countSmallerElement {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int x=obj.nextInt();
        obj.nextLine();
        String input=obj.nextLine();
        String inputArray[]=input.split(" ");
        ArrayList<Integer> list=new ArrayList<>();
        for(String s : inputArray){
            list.add(Integer.parseInt(s));
        }
        int ans=Solution.countElement(x,list);
        System.out.println(ans);
    }
}
class Solution{
    public static int countElement(int x,ArrayList<Integer> arr){
        int count=0;
        Collections.sort(arr);
        for(int num : arr){
            if(num<=x){
                count++;
            }else{
                break;
            }
        }
        return count;
    }
}
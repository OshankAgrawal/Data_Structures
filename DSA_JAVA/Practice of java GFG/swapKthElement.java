import java.util.ArrayList;
import java.util.Scanner;

public class swapKthElement {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        String strArr[]=str.split(",");
        ArrayList<Integer> list=new ArrayList<>();
        for(String s:strArr) list.add(Integer.parseInt(s));
        int k=obj.nextInt();
        System.out.println(list);
        SolutionSwapElement.swap(list, k);
        System.out.println(list);
        obj.close();
    }
}
class SolutionSwapElement{
    public static void swap(ArrayList<Integer> list,int k){
        int temp=list.get(k-1);
        int temp2=list.get(list.size()-k);
        list.set(k-1, temp2);
        list.set(list.size()-k, temp);
    }
}
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class reverseArray {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int m=obj.nextInt();
        obj.nextLine();
        String str=obj.nextLine();
        String strArray[]=str.split(" ");
        List<Integer> list=new ArrayList<>();
        for(String s:strArray) list.add(Integer.parseInt(s));
        SolutionReverseArray.getReverseArray(list, m, size);
        System.out.println(list);
        obj.close();
    }
}
class SolutionReverseArray{
    public static void getReverseArray(List<Integer> list,int m,int size){
        ArrayList<Integer> newList=new ArrayList<>();
        List<Integer> repeatedPart=new ArrayList<>();
        repeatedPart=list.subList(m+1, size);
        Collections.reverse(repeatedPart);
        for(int i=0;i<=m;i++){
            newList.add(list.get(i));
        }
        for(int i=0;i<repeatedPart.size();i++){
            newList.add(repeatedPart.get(i));
        }
    }
}
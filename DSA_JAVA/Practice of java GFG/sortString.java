import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
public class sortString {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        String ans=Solution.revString(str);
        System.out.println(ans);
        obj.close();
    }
}
class Solution{
    // The task is to sort it in lexicographically-descending order.
    public static String revString(String s){
        ArrayList<Character> list=new ArrayList<>();
        for(int i=0;i<s.length();i++){
            list.add(s.charAt(i));
        }
        Collections.sort(list);
        StringBuilder str=new StringBuilder();
        for(int i=list.size()-1;i>=0;i--){
            str.append(list.get(i));
        }
        return str.toString();
    }
}
import java.util.ArrayList;
import java.util.Scanner;

public class removeCommonCharacters {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str1=obj.nextLine();
        String str2=obj.nextLine();
        System.out.println(Solution.concatenatedString(str1, str2));
        obj.close();
    }
}
class Solution{
    public static String concatenatedString(String s1,String s2){
        ArrayList<Character> list1=new ArrayList<>();
        ArrayList<Character> list2=new ArrayList<>();
        for(int i=0;i<s1.length();i++){
            list1.add(s1.charAt(i));
        }
        for(int i=0;i<s2.length();i++){
            list2.add(s2.charAt(i));
        }
        ArrayList<Character> list3=new ArrayList<>(list1);
        list1.removeAll(list2);
        list2.removeAll(list3);
        StringBuilder str=new StringBuilder();
        for(int i=0;i<list1.size();i++){
            str.append(list1.get(i));
        }
        for(int i=0;i<list2.size();i++){
            str.append(list2.get(i));
        }
        if(str.length()==0){
            str.append(-1);
        }
        return str.toString();
    }
}
import java.util.HashSet;
import java.util.Scanner;

public class removDuplicate {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        System.out.println(Solution.removeDuplicateCharacter(str));
        obj.close();
    }
}
class Solution{
    public static String removeDuplicateCharacter(String s){
        HashSet<Character> set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            set.add(s.charAt(i));
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(set.contains(ch)){
                sb.append(ch);
                set.remove(ch);
            }
        }
        return sb.toString();
    }
}
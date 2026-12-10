import java.util.Scanner;

public class removeCharacter {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        System.out.println(Solution.removeChar(str));
        obj.close();
    }
}
class Solution{
    public static String removeChar(String s){
        StringBuilder str=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>47 && ch <58){
                str.append(ch);
            }
        }
        return str.toString();
    }
}
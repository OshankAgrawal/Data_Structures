import java.util.Scanner;

public class removeConsecutiveCharacters {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String s=obj.nextLine();
        Solution.removeCharacter(s);
        obj.close();
    }
}
class Solution{
    public static void removeCharacter(String s){
        StringBuilder str=new StringBuilder();
        str.append(s.charAt(0));
        for(int i=1;i<s.length();i++){
            int l=str.length();
            char ch=str.charAt(l-1);
            if(ch!=s.charAt(i)){
                str.append(s.charAt(i));
            }
        }
        System.out.println(str);
    }
}
import java.util.Scanner;

public class removeVowelsFromString {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        System.out.println(Solution.removeChar(str));
        obj.close();
    }
}
class Solution{
    public static String removeChar(String s){
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')){
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}
import java.util.Scanner;

public class goodString {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        System.out.println(Solution.isGoodString(str));
        obj.close();
    }
}
class Solution{
    public static String isGoodString(String s){
        String ans="YES";
        for(int i=0;i<s.length()-1;i++){
            char ch=s.charAt(i);
            char ch2=s.charAt(i+1);
            int int1=ch;
            int int2=ch2;
            if(!(int1-int2==1 || int2-int1==1 || int1-int2==25 || int2-int1==25)){
                ans="NO";
            }
        }
        return ans;
    }
}
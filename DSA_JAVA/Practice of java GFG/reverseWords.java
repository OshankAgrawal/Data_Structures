import java.util.*;
public class reverseWords {
    public static void main(String args[]){
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        String ans=Solution.reverse(str);
        System.out.println(ans);
        obj.close();
    }
}
class Solution{
    public static String reverse(String str){
        String array[]=str.split("\\.");
        StringBuilder string=new StringBuilder();
        for(int i=array.length-1;i>=0;i--){
            string.append(array[i]);
            if(i>0) string.append(".");
        }
        return string.toString();
    }
}
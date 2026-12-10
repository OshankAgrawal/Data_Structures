import java.util.*;
public class lastIdxOfCharacter {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        char ch=obj.next().charAt(0);
        System.out.println(Solution.lastIdx(str, ch));
        obj.close();
    }
}
class Solution{
    public static int lastIdx(String s,char ch){
        int idx=-1;
        for(int i=s.length()-1;i>=0;i--){
            if(s.charAt(i)==ch){
                idx=i;
                break;
            }
        }
        return idx;
    }
}
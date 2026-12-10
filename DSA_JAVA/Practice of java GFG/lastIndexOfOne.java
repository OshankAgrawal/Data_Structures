import java.util.Scanner;

public class lastIndexOfOne {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        int ans=Solution.lastIndex(str);
        System.out.println("Last index of one is "+ans);
        obj.close();
    }
}
class Solution{
    public static int lastIndex(String s){
        int idx=-1;
        for(int i=s.length()-1;i>=0;i--){
            if(s.charAt(i)=='1'){
                idx=i;
                break;
            }
        }
        return idx;
    }
}
import java.util.Scanner;

public class segments {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        System.out.println(Solution.oneSegment(str));
        obj.close();
    }
}
class Solution{
    public static boolean oneSegment(String s){
        StringBuilder sb=new StringBuilder(s);
        while(sb.charAt(0)=='0'){
            sb.deleteCharAt(0);
        }
        boolean flag=true;
        while(sb.charAt(0)=='1'){
            sb.deleteCharAt(0);
            if(sb.length()==0){
                break;
            }
        }
        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)=='1'){
                flag=false;
                break;
            }
        }
        return flag;
    }
}
import java.util.Scanner;

public class checkString {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        if(Solution.check(str)){
            System.out.println("YES.");
        }else{
            System.out.println("NO.");
        }
        obj.close();
    }
}
class Solution{
    public static Boolean check(String s){
        Boolean flag=true;
        char ch=s.charAt(0);
        for(int i=1;i<s.length();i++){
            if(ch!=s.charAt(i)){
                flag=false;
                break;
            }
        }
        return flag;
    }
}
import java.util.Scanner;

public class checkForBinary {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        if(Solution.isBinary(str)){
            System.out.println("True\nString is Binary string.");
        }else{
            System.out.println("False\nString is not Binary string.");
        }
        obj.close();
    }
}
class Solution{
    public static boolean isBinary(String s){
        boolean flag=true;
        for(int i=0;i<s.length();i++){
            if(!(s.charAt(i)=='0' || s.charAt(i)=='1')){
                flag=false;
                break;
            }
        }
        return flag;
    }
}
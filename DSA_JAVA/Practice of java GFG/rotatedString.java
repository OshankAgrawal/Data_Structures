import java.util.Scanner;
public class rotatedString {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str1=obj.nextLine();
        String str2=obj.nextLine();
        boolean ans=Solution.isRotated(str1,str2);
        if(ans){
            System.out.println("String can be rotated.");
        }else{
            System.out.println("String cannot be rotated.");
        }
        obj.close();
    }
}
class Solution{
    public static boolean isRotated(String s1,String s2){
        boolean flag=false;
        if(s1.length()==1){
            return flag;
        }else{
            StringBuilder str=new StringBuilder(s1);
            String temp=str.substring(0,2);
            str.delete(0, 2);
            str.append(temp);
            String mj=str.toString();
            if(mj.equals(s2)){
                flag=true;
            }else{
                StringBuilder str2=new StringBuilder(s1);
                int n=s1.length();
                String temp1=str2.substring(n-2,n);
                str2.delete(n-2,n);
                str2.insert(0,temp1);
                String ml=str2.toString();
                if(ml.equals(s2)){
                    flag=true;
                }
            }
            return flag;
        }
    }
}
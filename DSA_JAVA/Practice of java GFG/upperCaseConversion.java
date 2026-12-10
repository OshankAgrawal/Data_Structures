import java.util.Scanner;

public class upperCaseConversion {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        System.out.println(Solution.convert(input));
        obj.close();
    }
}
class Solution{
    public static String convert(String s){
        String arr[]=s.split(" ");
        StringBuilder str=new StringBuilder();
        for(int i=0;i<arr.length;i++){
            StringBuilder ch=new StringBuilder(arr[i]);
            int idx=ch.charAt(0);
            idx=idx-32;
            String rep=Character.toString(idx);
            ch.replace(0, 1, rep);
            str.append(ch);
            str.append(" ");
        }
        return str.toString();
    }
}
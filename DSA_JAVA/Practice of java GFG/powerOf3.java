import java.util.Scanner;

public class powerOf3 {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        System.out.println(Solution.check(num));
        obj.close();
    }
}
class Solution{
    public static String check(int n){
        String str="No";
        int i=0;
        while(Math.pow(3, i)<=n){
            if(Math.pow(3, i)==n){
                str="Yes";
                break;
            }
            i++;
        }
        return str;
    }
}
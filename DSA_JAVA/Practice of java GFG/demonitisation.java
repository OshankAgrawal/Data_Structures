import java.util.ArrayList;
import java.util.Scanner;

public class demonitisation {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String s=obj.nextLine();
        String m=obj.nextLine();
        String n=obj.nextLine();
        Solution.changeString(s, m, n);
    }
}
class Solution{
    public static void changeString(String s,String m,String n){
        StringBuilder Slist=new StringBuilder(s);
        StringBuilder Mlist=new StringBuilder(m);
        StringBuilder Nlist=new StringBuilder(n);
        Slist.sub
        if(Slist.length()==0){
            Slist.append(-1);
            System.out.println(-1);
        }
    }
}
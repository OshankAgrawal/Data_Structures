import java.util.ArrayList;
import java.util.Scanner;

public class createSequence {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        long num=obj.nextLong();
        System.out.println(Solution.sequence(num));
        obj.close();
    }
}
class Solution{
    public static ArrayList<Long> sequence(long n){
        ArrayList<Long> list=new ArrayList<>();
        for(int i=0;i<=n;i++){
            String str=Integer.toString(i);
            if(!(str.contains("0") || str.contains("1") || str.contains("3") || str.contains("4") || str.contains("6") || str.contains("7") || str.contains("8") || str.contains("9"))){
                long num=Integer.parseInt(str);
                list.add(num);
            }
        }
        return list;
    }
}
import java.util.ArrayList;
import java.util.Scanner;

public class pronicNumber {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        System.out.println(SolutionPronicNUmber.pronicNumber(num));
    }
}
class SolutionPronicNUmber{
    public static ArrayList<Integer> pronicNumber(int n){
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=1;i<=n;i++){
            int nextNumber=i*(i-1);
            if(nextNumber>=n){
                break;
            }else{
                list.add(nextNumber);
            }
        }
        return list;
    }
}
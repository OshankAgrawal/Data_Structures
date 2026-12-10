import java.util.Scanner;

public class decimalToBinaryLessThan1 {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        double num=obj.nextDouble();
        System.out.println(Solution.convert(num));
        obj.close();
    }
}
class Solution{
    public static String convert(double n){
        String str="ERROR";
        StringBuilder sb=new StringBuilder("0.");
        double num=n;
        int count=0;
        while(num!=0){
            double check=num*2;
            if(check >= 1){
                check--;
                sb.append("1");
                num=check;
            }else{
                sb.append("0");
                num=check;
            }
            count++;
            if(count==32){
                break;
            }
        }
        if(count<32){
            str=sb.toString();
        }
        return str;
    }
}
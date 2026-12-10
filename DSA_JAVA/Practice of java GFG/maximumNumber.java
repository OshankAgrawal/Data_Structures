import java.util.Scanner;

public class maximumNumber {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        System.out.println(SolutionMaximumNumber.findMax(str));
        obj.close();
    }
}
class SolutionMaximumNumber{
    public static String findMax(String s){
        int arr[]=new int[10];
        for(int i=0;i<s.length();i++){
            int idx=Integer.parseInt(s.substring(i, i+1));
            arr[idx]++;
        }
        StringBuilder sb=new StringBuilder();
        for(int i=9;i>=0;i--){
            for(int j=1;j<=arr[i];j++){
                sb.append(i);
            }
        }
        return sb.toString();
    }
}
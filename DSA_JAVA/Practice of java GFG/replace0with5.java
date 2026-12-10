import java.util.Scanner;

public class replace0with5 {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        System.out.println(convert(num));
        obj.close();
    }
    public static int convert(int num){
        String str=Integer.toString(num);
        StringBuilder sb=new StringBuilder(str);
        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)=='0'){
                sb.replace(i, i+1, "5");
            }
        }
        str=sb.toString();
        return Integer.parseInt(str);
    }
}

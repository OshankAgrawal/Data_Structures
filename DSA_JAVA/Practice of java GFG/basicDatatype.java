import java.util.Scanner;

public class basicDatatype {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        Solution sc=new Solution();
        System.out.println(sc.javaIntType(obj));
        System.out.println(sc.javaStringType(obj));
        System.out.println(sc.javaFloatType(obj));
        obj.close();
    }
}
class Solution {
    int javaIntType(Scanner sc) {
        int num=sc.nextInt();
        sc.nextLine();
        return num;
    }
    String javaStringType(Scanner sc) {
        String str=sc.nextLine();
        return str;
    }
    float javaFloatType(Scanner sc) {
        float num=sc.nextFloat();
        return num;
    }
}
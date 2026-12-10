import java.util.Scanner;

public class takingInput {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int t=obj.nextInt();
        while(t-- >0){
            int a=obj.nextInt();
            double b=obj.nextDouble();
            long c=obj.nextLong();
            byte d=obj.nextByte();
            obj.nextLine();
            String s=obj.nextLine();
            
            System.out.println(a);
            System.out.println(b);
            System.out.println(c);
            System.out.println(d);
            System.out.println(s);
        }
        obj.close();
    }
}

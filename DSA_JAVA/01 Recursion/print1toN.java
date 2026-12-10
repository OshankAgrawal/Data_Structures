import java.util.Scanner;

public class print1toN{
    public static void print(int i){
        if(i==0){
            return;
        }
        print(i-1);
        System.out.print(i+" ");
        return;
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        print(num);
        obj.close();
    }
}
import java.util.Scanner;
public class cubeRoot {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        Solution sc=new Solution();
        System.out.println(sc.answer(num));
        obj.close();
    }
}
class Solution{
    int answer(int N){
        double an=Math.pow(N,1.0/3.0);
        System.out.println(an);
        return (int)an;
    }
}
import java.util.Scanner;
public class countSquares {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        Solution sc=new Solution();
        System.out.println(sc.answer(num));
        obj.close();
    }
}
class Solution{
    int answer(int n){
        double check=Math.sqrt(n);
        int con=(int)check;
        if(con*con==n){
            con--;
        }
        return con;
    }
}
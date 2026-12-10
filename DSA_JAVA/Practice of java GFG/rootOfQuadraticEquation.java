import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class rootOfQuadraticEquation {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int A=obj.nextInt();
        int B=obj.nextInt();
        int C=obj.nextInt();
        Solution sc=new Solution();
        double ans[]=sc.findRoot(A, B, C);
        if(ans.length==1){
            System.out.println((int)ans[0]);
        }else{
            for(int i=0;i<ans.length;i++){
                System.out.print(ans[i]+" ");
            }
        }
    }
}
class Solution{
    double[] findRoot(int a,int b,int c){
        ArrayList<Double> list=new ArrayList<>();
        int D=(b*b)-(4*a*c);
        double rD=Math.pow(D, 1.0/2);
        System.out.println(D);
        System.out.println(rD);
        if(D>=0){
            double x1=(0-b+rD)/(2.0*a);
            double x2=(0-b-rD)/(2.0*a);
            list.add(x1);
            list.add(x2);
        }else{
            list.add(-1.0);
        }
        Collections.sort(list);
        double ans[]=new double[list.size()];
        for(int i=0;i<list.size();i++){
            ans[i]=list.get(i);
        }
        return ans;
    }
}
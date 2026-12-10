import java.util.ArrayList;
import java.util.Scanner;

public class numberPattern {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        ans=Solution.printPattern(num);
        for(int i=0;i<ans.size();i++){
            for(int j=0;j<ans.get(i).size();j++){
                System.out.print(ans.get(i).get(j)+" ");
            }
            System.out.println();
        }
        obj.close();
    }
}
class Solution{
    public static ArrayList<ArrayList<Integer>> printPattern(int n){
        ArrayList<ArrayList<Integer>> mat=new ArrayList<>();
        int p=1;
        int q=(n*n)+1;
        for(int i=0;i<=n;i++){
            ArrayList<Integer> row=new ArrayList<>();
            int k=1;
            for(k=1;k<=n-i;k++){
                row.add(p);
                p++;
            }
            int j=1;
            for(j=1;j<=n-i;j++){
                row.add(q);
                q++;
            }
            q=q-j-j+3;
            mat.add(row);
        }
        return mat;
    }
}
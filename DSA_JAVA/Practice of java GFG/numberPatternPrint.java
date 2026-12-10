import java.util.ArrayList;
import java.util.Scanner;

public class numberPatternPrint{
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        ArrayList<String> ans=new ArrayList<>();
        ans=Solution.printPattern(num);
        for(int i=0;i<ans.size();i++){
            System.out.println(ans.get(i));
        }
        obj.close();
    }
}
class Solution{
    public static ArrayList<String> printPattern(int n){
        ArrayList<String> mat=new ArrayList<>();
        int p=1;
        int q=(n*n)+1;
        for(int i=0;i<n;i++){
            StringBuilder row=new StringBuilder();
            for(int l=1;l<=i;l++){
                row.append("--");
            }
            int k=1;
            for(k=1;k<=n-i;k++){
                row.append(Integer.toString(p));
                row.append("*");
                p++;
            }
            int idx=row.length()-1;
            row.deleteCharAt(idx);
            int j=1;
            for(j=1;j<=n-i;j++){
                row.append("*");
                row.append(Integer.toString(q));
                q++;
            }
            q=q-j-j+3;
            mat.add(row.toString());
        }
        return mat;
    }
}
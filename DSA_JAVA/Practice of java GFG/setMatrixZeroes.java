import java.util.Scanner;

public class setMatrixZeroes {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int t=obj.nextInt();
        while(t-->0){
            int m=obj.nextInt();
            int n=obj.nextInt();
            int mat[][]=new int[m][n];
            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    mat[i][j]=obj.nextInt();
                }
            }
            Solution.setZeroes(mat);
            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    System.out.print(mat[i][j]+" ");
                }
                System.out.println();
            }
        }
        obj.close();
    }
}
class Solution{
    public static void setZeroes(int mat[][]){
        int m=mat.length;
        int n=mat[0].length;
        boolean row[]=new boolean[m];
        boolean col[]=new boolean[n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j]==0){
                    row[i]=true;
                    col[j]=true;
                }
            }
        }
        for(int i=0;i<m;i++){
            if(row[i]){
                for(int j=0;j<n;j++){
                    mat[i][j]=0;
                }
            }else{
                for(int j=0;j<n;j++){
                    if(col[j]){
                        mat[i][j]=0;
                    }
                }
            }
        }
        System.out.println();
    }
}
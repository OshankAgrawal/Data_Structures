import java.util.Scanner;

public class forestEscape {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int n=obj.nextInt();
        int m=obj.nextInt();
        obj.nextLine();
        String mat[][]=new String[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                mat[i][j]=obj.next();
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
    }
}
class SolutionForest{
    public static boolean escapeForest(int n,int m,int grid[][]){
        
    }
}
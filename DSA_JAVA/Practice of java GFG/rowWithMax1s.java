import java.util.ArrayList;
import java.util.Scanner;

public class rowWithMax1s {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        input = input.replace("][", "],[");
        ArrayList<ArrayList<Integer>> mat=new ArrayList<>();
        String rows[]=input.split("],\\s*\\[");
        for(String row : rows){
            row=row.replaceAll("[\\[\\]]", "");
            ArrayList<Integer> introw=new ArrayList<>();
            for(String num : row.split(",")){
                introw.add(Integer.parseInt(num.trim()));
            }
            mat.add(introw);
        }
        solutionWithMaxRow sc=new solutionWithMaxRow();
        int result=sc.ansRow(convertListToArray(mat));
        System.out.println(result);
        obj.close();
    }
    public static int[][] convertListToArray(ArrayList<ArrayList<Integer>> mat){
        int row=mat.size();
        int col=mat.get(0).size();
        int arr[][]=new int[row][col];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                arr[i][j]=mat.get(i).get(j);
            }
        }
        return arr;
    }
}
class solutionWithMaxRow{
    int ansRow(int arr[][]){
        int idx=-1;
        int row=arr.length;
        int col=arr[0].length;
        int rowArr[]=new int[row];
        for(int i=0;i<row;i++){
            int sum=0;
            for(int j=0;j<col;j++){
                sum=sum+arr[i][j];
            }
            rowArr[i]=sum;
        }
        int max=0;
        for(int i=0;i<row;i++){
            if(max<=rowArr[i]){
                max=rowArr[i];
            }
        }
        for(int i=0;i<row;i++){
            if(max==rowArr[i]){
                idx=i;
                break;
            }
        }
        return idx;
    }
}
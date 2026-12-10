import java.util.Scanner;

public class twoRepeatedElements {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        int num=obj.nextInt();
        String strArray[]=str.split(",");
        int array[]=new int[strArray.length];
        for(int i=0;i<array.length;i++){
            String s=strArray[i].trim();
            array[i]=Integer.parseInt(s);
        }
        int ans[]=SolutionRepeatedElement.twoRepeated(array,num);
        for(int n:ans) System.out.print(n+" ");
        obj.close();
    }
}
class SolutionRepeatedElement{
    public static int[] twoRepeated(int arr[],int n){
        int ans[]=new int[2];
        int array[]=new int[n];
        for(int i=0;i<arr.length;i++){
            array[arr[i]-1]++;
            if(array[arr[i]-1]==2 && ans[0]==0){
                ans[0]=arr[i];
            }else if(array[arr[i]-1]==2 && ans[0]!=0){
                ans[1]=arr[i];
            }
        }
        return ans;
    }
}
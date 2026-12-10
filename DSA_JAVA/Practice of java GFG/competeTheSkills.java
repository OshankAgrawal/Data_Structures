import java.util.ArrayList;
import java.util.Scanner;

public class competeTheSkills {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input1=obj.nextLine();
        String inputArray1[]=input1.split(",");
        int arr1[]=new int[inputArray1.length];
        for(int i=0;i<arr1.length;i++) arr1[i]=Integer.parseInt(inputArray1[i]);
        String input2=obj.nextLine();
        String inputArray2[]=input2.split(",");
        int arr2[]=new int[inputArray2.length];
        for(int i=0;i<arr2.length;i++) arr2[i]=Integer.parseInt(inputArray2[i]);
        System.out.println(SolutionCompareSkills.scores(arr1, arr2));
        obj.close();
    }
}
class SolutionCompareSkills{
    public static ArrayList<Integer> scores(int arr1[],int arr2[]){
        ArrayList<Integer> list=new ArrayList<>();
        list.add(0);
        list.add(1);
        for(int i=0;i<arr1.length;i++){
            if(arr1[i]>arr2[i]) list.set(0, list.get(0)+1);
            else if(arr1[i]<arr2[i]) list.set(1, list.get(1)+1);
        }
        return list;
    }
}
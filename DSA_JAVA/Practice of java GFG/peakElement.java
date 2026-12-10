import java.util.Scanner;

public class peakElement {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        String strArray[]=str.split(",");
        int array[]=new int[strArray.length];
        for(int i=0;i<array.length;i++){
            String s=strArray[i].trim();
            array[i]=Integer.parseInt(s);
        }
        System.out.println(SolutionPeakElement.peakElement(array));
        obj.close();
    }
}
class SolutionPeakElement{
    public static int peakElement(int arr[]){
        int max=arr[0],idx=0;
        for(int i=1;i<arr.length;i++){
            if(max<=arr[i]){
                max=arr[i];
                idx=i;
            }
        }
        return idx;
    }
}
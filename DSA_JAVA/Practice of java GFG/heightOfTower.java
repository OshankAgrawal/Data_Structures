import java.util.ArrayList;
import java.util.*;

public class heightOfTower {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        String inputArray[]=input.split(" ");
        ArrayList<Integer> list=new ArrayList<>();
        for(String s : inputArray){
            list.add(Integer.parseInt(s));
        }
        int array[]=new int[list.size()];
        for(int i=0;i<list.size();i++){
            array[i]=list.get(i);
        }
        int var=obj.nextInt();
        Solution sc=new Solution();
        System.out.println(sc.answer(array,var));
    }
}
class Solution{
    int answer(int arr[], int k){
        int array[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            array[i]=arr[i];
        }
        Arrays.sort(arr);
        int ans=0;
        int size=arr.length;
        for(int i=0;i<size;i++){
            if(arr[i]<(arr[size-1])/2){
                arr[i]=arr[i]+k;
            }else{
                arr[i]=arr[i]-k;
                if(arr[i]<0){
                    for(int j=0;i<array.length;j++){
                        arr[j]=array[j];
                    }
                }
                break;
            }
        }
        for(int i=0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        for(int i=0;i<size;i++){
            System.out.print(array[i]+" ");
        }
        System.out.println();
        ans=arr[size-1]-arr[0];
        return ans;
    }
}
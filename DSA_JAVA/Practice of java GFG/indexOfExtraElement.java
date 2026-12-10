import java.util.HashSet;
import java.util.Scanner;
public class indexOfExtraElement {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int array1[]=new int[size];
        int array2[]=new int[size-1];
        for(int i=0;i<size;i++){
            array1[i]=obj.nextInt();
        }
        for(int i=0;i<size-1;i++){
            array2[i]=obj.nextInt();
        }
        Solution sc=new Solution();
        System.out.println(sc.extraElement(array1, array2));
        obj.close();
    }
}
class Solution{
    int extraElement(int arr1[],int arr2[]){
        int ans=0;
        HashSet<Integer> set=new HashSet<>();
        for(int num:arr2){
            set.add(num);
        }
        for(int i=0;i<arr1.length;i++){
            if(set.contains(arr1[i])){
                continue;
            }else{
                ans=i;
                break;
            }
        }
        return ans;
    }
}
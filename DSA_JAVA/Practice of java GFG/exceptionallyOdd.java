import java.util.HashMap;
import java.util.Scanner;

public class exceptionallyOdd {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=obj.nextInt();
        }
        System.out.println(Solution.oddOccurences(size, arr));
        obj.close();
    }
}
class Solution{
    public static int oddOccurences(int n,int arr[]){
        int ans=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num : arr){
            if(map.containsKey(num)){
                map.put(num, map.get(num)+1);
            }else{
                map.put(num, 1);
            }
        }
        for(HashMap.Entry<Integer,Integer> ele : map.entrySet()){
            if(ele.getValue()%2 != 0){
                ans=ele.getKey();
                break;
            }
        }
        return ans;
    }
}
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Scanner;
public class firstNonRepatingElement {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int size=obj.nextInt();
        int array[]=new int[size];
        for(int i=0;i<size;i++){
            array[i]=obj.nextInt();
        }
        Solution sc=new Solution();
        System.out.println(sc.nonReparingElement(array));
        obj.close();
    }
}
class Solution{
    int nonReparingElement(int arr[]){
        int ans=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num : arr){
            if(map.containsKey(num)){
                map.put(num, map.get(num)+1);
            }else{
                map.put(num, 1);
            }
        }
        ArrayList<Integer> array=new ArrayList<>();
        for(HashMap.Entry<Integer,Integer> element:map.entrySet()){
            if(element.getValue()==1){
                array.add(element.getKey());
            }
        }
        for(int i=0;i<arr.length;i++){
            if(array.contains(arr[i])){
                ans=arr[i];
                break;
            }
        }
        return ans;
    }
}
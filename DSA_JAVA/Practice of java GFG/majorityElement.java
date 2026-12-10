import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
// Given an array arr. Find the majority element in the array.
// If no majority exists, return -1.
// A majority element in an array is an element that appears
//strictly more than arr.size()/2 times in the array
public class majorityElement {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        String[] inputArray=input.split(" ");
        ArrayList<Integer> array=new ArrayList<>();
        for(String s : inputArray){
            array.add(Integer.parseInt(s));
        }
        int[] arr=new int[array.size()];
        for(int i=0;i<array.size();i++){
            arr[i]=array.get(i);
        }
        Solution sc=new Solution();
        System.out.println(sc.answer(arr));
        obj.close();
    }
}
class Solution{
    int answer(int arr[]){
        int ans=-1;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num : arr){
            if(map.containsKey(num)){
                map.put(num,map.get(num)+1);
            }else{
                map.put(num, 1);
            }
        }
        System.out.println(map);
        for(HashMap.Entry<Integer,Integer> ele : map.entrySet()){
            if(ele.getValue()>arr.length/2){
                ans=ele.getKey();
            }
        }
        return ans;
    }
}
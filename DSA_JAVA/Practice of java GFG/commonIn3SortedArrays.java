import java.util.HashSet;
import java.util.ArrayList;
import java.util.Scanner;

public class commonIn3SortedArrays {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String input=obj.nextLine();
        String[] inputarray=input.split(" ");
        ArrayList<Integer> arr1=new ArrayList<>();
        for(String s : inputarray){
            arr1.add(Integer.parseInt(s));
        }
        input=obj.nextLine();
        inputarray=input.split(" ");
        ArrayList<Integer> arr2=new ArrayList<>();
        for(String s : inputarray){
            arr2.add(Integer.parseInt(s));
        }
        input=obj.nextLine();
        inputarray=input.split(" ");
        ArrayList<Integer> arr3=new ArrayList<>();
        for(String s : inputarray){
            arr3.add(Integer.parseInt(s));
        }
        Solution sc=new Solution();
        System.out.println(sc.commonElements(arr1, arr2, arr3));
        obj.close();
    }
}
class Solution {
    public ArrayList<Integer> commonElements(ArrayList<Integer> arr1, ArrayList<Integer> arr2, ArrayList<Integer> arr3) {
        ArrayList<Integer> answer=new ArrayList<>();

        // Method 1
        // for(int num : arr1){
        //     if(arr2.contains(num) && arr3.contains(num)){
        //         if(answer.contains(num)){
        //             continue;
        //         }else{
        //             answer.add(num);
        //         }
        //     }
        // }


        // Method 2
        // HashSet<Integer> set1=new HashSet<>(arr1);
        // HashSet<Integer> set2=new HashSet<>();
        // for(int num : arr2){
        //     if(set1.contains(num)){
        //         set2.add(num);
        //     }
        // }
        // for(int num : arr3){
        //     if(set2.contains(num) && !answer.contains(num)){
        //         answer.add(num);
        //     }
        // }


        // Mehod 3
        // HashSet<Integer> set2=new HashSet<>(arr2);
        // HashSet<Integer> set3=new HashSet<>(arr3);
        // for(int num : arr1){
        //     if(set2.contains(num) && set3.contains(num)){
        //         if(answer.contains(num)){
        //             continue;
        //         }else{
        //             answer.add(num);
        //         }
        //     }
        // }

        // Method 4
        HashSet<Integer> set1=new HashSet<>(arr1);
        HashSet<Integer> set2=new HashSet<>(arr2);
        HashSet<Integer> set3=new HashSet<>(arr3);
        set2.retainAll(set3);
        set1.retainAll(set2);
        answer.addAll(set1);

        // Mandatory part in all Methods
        if(answer.isEmpty()){
            answer.add(-1);
        }
        return answer;
    }
}
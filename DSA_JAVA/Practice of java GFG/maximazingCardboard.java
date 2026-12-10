import java.util.HashMap;
import java.util.Scanner;

public class maximazingCardboard {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        String arr[]=str.split(",");
        int nums[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            nums[i]=Integer.parseInt(arr[i].trim());
        }
        System.out.println(Solution.calculateDifference(nums));
        System.out.println(SolutionCardboard.cardboard(nums));
        obj.close();
    }
}
class SolutionCardboard{
    public static int cardboard(int arr[]){
        int countSquare=0;
        int countRect=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:arr){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        for (int key : map.keySet()) {
            int count = map.get(key);
            countSquare += count / 4;
            count %= 4;
            countRect += count / 2;
        }
        return Math.abs(countSquare - (countRect)/2);
    }
}
class Solution{
    public static int calculateDifference(int[] arr) {
        HashMap<Integer, Integer> freq = new HashMap<>();

        // Count occurrences of each number
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        // System.out.println(freq);
        int squares = 0, rectangles = 0;

        // Process each unique number
        for (int key : freq.keySet()) {
            int count = freq.get(key);

            // Form squares first (4 of the same number)
            squares += count / 4;
            count %= 4;

            // Form rectangles from remaining pairs
            rectangles += count / 2;
            
            // System.out.println(squares+" "+rectangles);
        }
        // System.out.println(squares+" "+rectangles);
        // Return the absolute difference
        return Math.abs(squares - (rectangles)/2);
    }
}
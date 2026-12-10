import java.util.ArrayList;
import java.util.Scanner;

public class printSeries {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        System.out.println(SolutionPrint.pattern(num));
        SolutionPrint.patternRec(num);
        SolutionPrint.patternRecRev(num);
        System.out.println(SolutionPrint.print(num));
        obj.close();
    }
}
class SolutionPrint{
    public static ArrayList<Integer> pattern(int num){
        ArrayList<Integer> list=new ArrayList<>();
        int i=num;
        for(;i>0;i=i-5){
            list.add(i);
        }
        for(;i<=num;i=i+5){
            list.add(i);
        }
        return list;
    }
    public static ArrayList<Integer> print(int num){
        ArrayList<Integer> list=new ArrayList<>();
        generatePattern(num, num, true, list);
        return list;
    }
    public static void patternRec(int num){
        if(num<0){
            return;
        }
        System.out.print(num+" ");
        patternRec(num-5);
    }
    public static void patternRecRev(int num){
        if(num<0){
            return;
        }
        patternRecRev(num-5);
        System.out.print(num+" ");
    }
    private static void generatePattern(int current,int original,boolean descending,ArrayList<Integer> list){
        // Add the current number to the result list
        list.add(current);

        // Base case: if we return to the original number in ascending phase, stop recursion
        if (current == original && !descending) {
            return;
        }

        // If in the descending phase
        if (descending) {
            if (current - 5 > 0) {
                generatePattern(current - 5, original, true, list);
            } else {
                generatePattern(current - 5, original, false, list); // Switch to ascending
            }
        } else { // If in the ascending phase
            generatePattern(current + 5, original, false, list);
        }
    }
}
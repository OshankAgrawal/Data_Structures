import java.util.*;
public class swapping {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int num1 = obj.nextInt();
        int num2 = obj.nextInt();

        // Calling the static method without creating an instance of Solution
        List<Integer> ans = Solution.get(num1, num2);

        // Print the swapped values
        System.out.println("Swapped values: " + ans.get(0) + " " + ans.get(1));
        obj.close();
    }
}
class Solution {
    static List<Integer> get(int a, int b) {
        // Swapping values without using a third variable
        a = a + b;
        b = a - b;
        a = a - b;

        // Create a list and return the swapped values
        List<Integer> result = new ArrayList<>();
        result.add(a);
        result.add(b);
        return result;
    }
}
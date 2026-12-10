import java.util.Scanner;

public class virusInfection {
    // Both the soluton is in TLE
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str=obj.nextLine();
        int k=obj.nextInt();
        System.out.println(SolutionVirus.solve(str, k));
        System.out.println(Solution.totalInfected(str, k));
        obj.close();
    }
}
class SolutionVirus{
    public static int solve(String s,int k){
        int n=s.length();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='1'){
                for(int j=1;j<=k;j++){
                    if(!((i-j)<0)) 
                        arr[i-j]=1;
                    if(!((j+i)>=n))
                        arr[i+j]=1;
                    arr[i]=1;
                }
            }
        }
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
        }
        return sum;
    }
}
class Solution {
    public static int totalInfected(String s, int K) {
        int n = s.length();
        boolean[] infected = new boolean[n]; // Array to track infected people

        // Mark the initially infected people
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                infected[i] = true;

                // Infect people to the left
                for (int j = i - 1; j >= Math.max(0, i - K); j--) {
                    infected[j] = true;
                }

                // Infect people to the right
                for (int j = i + 1; j <= Math.min(n - 1, i + K); j++) {
                    infected[j] = true;
                }
            }
        }

        // Count the total number of infected people
        int totalInfected = 0;
        for (boolean person : infected) {
            if (person) totalInfected++;
        }

        return totalInfected;
    }
}
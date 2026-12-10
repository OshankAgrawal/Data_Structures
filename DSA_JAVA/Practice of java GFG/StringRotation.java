import java.util.Scanner;

public class StringRotation {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String str1=obj.nextLine();
        String str2=obj.nextLine();
        if(Solution.areRotation(str1, str2)){
            System.out.println("String can be rotated.");
        }else{
            System.out.println("String can't be rotated.");
        }
        if(Solution2.areRotation(str1, str2)){
            System.out.println("String can be rotated.");
        }else{
            System.out.println("String can't be rotated.");
        }
        if(Solution3.areRotation(str1, str2)){
            System.out.println("String can be rotated.");
        }else{
            System.out.println("String can't be rotated.");
        }
    }
}
class Solution{
    // This solution takes O(n^2) time completity.
    public static boolean areRotation(String s1,String s2){
        int n=s1.length();
        boolean flag=false;
        if(s1.equals(s2)){
            flag=true;
            return flag;
        }
        StringBuilder str=new StringBuilder(s1);
        while(n-->0){
            String temp=str.substring(0,1);
            str.delete(0, 1);
            str.append(temp);
            String s3=str.toString();
            if(s3.equals(s2)){
                flag=true;
                break;
            }
        }
        return flag;
    }
}
class Solution2{
    // This solution takes O(n) time completity.
    public static boolean areRotation(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        String concatenated = s1 + s1;
        return concatenated.contains(s2);
    }
    
}
class Solution3 {
    public static boolean areRotation(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        
        String concatenated = s1 + s1;
        return kmpSearch(concatenated, s2);
    }

    // KMP Search Algorithm
    private static boolean kmpSearch(String text, String pattern) {
        int[] lps = computeLPSArray(pattern);
        int i = 0; // index for text
        int j = 0; // index for pattern
        while (i < text.length()) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }
            if (j == pattern.length()) {
                return true; // Found the pattern
            } else if (i < text.length() && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        return false;
    }

    // Compute LPS array for KMP algorithm
    private static int[] computeLPSArray(String pattern) {
        int[] lps = new int[pattern.length()];
        int len = 0;
        int i = 1;
        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }
}
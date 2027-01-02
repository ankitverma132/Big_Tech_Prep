// 647. Palindromic Substrings

public class PalindromeSubstring_Med {
    public static int countSubstrings(String s) {
        int count = 0;
        for(int i = 0; i < s.length(); i++){
            count = count + expend(s, i, i) + expend(s, i, i+1);
        }
        return count;
    }
    public static int expend(String s, int si, int ei) {
        int count = 0;
        while (si >= 0 && ei < s.length() && s.charAt(si) == s.charAt(ei)) {
            si--;
            ei++;
            count++;
        }
        return count;
    }
    public static void main(String[] args) {
        String s = "aaa";
        System.out.println(countSubstrings(s));
    }
}
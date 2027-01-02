public class Palindrome_Easy {

    public static boolean isAlphaNum(char ch){
        return (ch >= 'a' && ch <= 'z') ||
                (ch >= 'A' && ch <= 'Z') ||
                (ch >= '0' && ch <= '9');
    }
    public static boolean isPalindrome(String s) {

        int i = 0, j = s.length()-1;
        while (i < j) {
            while(i<s.length() && !isAlphaNum(s.charAt(i))){
                i++;
            }
            while(j>=0 && !isAlphaNum(s.charAt(j))){
                j--;
            }
            if(i > j){
                break;
            }
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        String s = ".,";
        System.out.println(isPalindrome(s));
    }
}

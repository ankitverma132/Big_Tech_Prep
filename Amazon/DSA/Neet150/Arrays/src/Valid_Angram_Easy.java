import java.util.HashMap;
import java.util.Map;

//Given two strings s and t, return true if t is an anagram of s, and false otherwise.
//
//
//
//        Example 1:
//
//Input: s = "anagram", t = "nagaram"
//
//Output: true
//
//Example 2:
//
//Input: s = "rat", t = "car"
//
//Output: false
//
//
//
//Constraints:
//
//        1 <= s.length, t.length <= 5 * 104
//s and t consist of lowercase English letters.


public class Valid_Angram_Easy {

    public static boolean isValidAngram(String s, String t){

        if(s.length()!=t.length()){
            return false;
        }
        int[] arr = new int[26];
        for(char c : s.toCharArray()){
            arr[c - 'a'] =  arr[c - 'a']+ 1;
        }
        for(char c : t.toCharArray()){
            arr[c - 'a'] = arr[c-'a']-1;
        }
        for(int n : arr){
            if(n!=0){
                return false;
            }
        }

        return true;
    }
    public static boolean isValidAngram256Char(String s, String t){

        if(s.length()!=t.length()){
            return false;
        }
        int[] arr = new int[256];
        for(char c : s.toCharArray()){
            arr[c] =  arr[c]+ 1;
        }
        for(char c : t.toCharArray()){
            arr[c] = arr[c]-1;
        }
        for(int n : arr){
            if(n!=0){
                return false;
            }
        }

        return true;
    }
    public static boolean isValidAngramHashMap(String s, String t){

        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character, Integer> freq = new HashMap<>();
        for(char c : s.toCharArray()){
            if(freq.containsKey(c)){
                freq.put(c, freq.get(c)+1);
            } else{
                freq.put(c,1);
            }
        }
        for(char c : t.toCharArray()){
            if(freq.containsKey(c)){
                freq.put(c, freq.get(c)-1);
            } else{
                return false;
            }
        }

        for(char c : t.toCharArray()){
            if(freq.get(c)!=0){
                return false;
            }
        }
        return true;
    }



    public static void main(String[] args) {
        System.out.println(isValidAngram256Char("anagram", "nagaram")); // true
        System.out.println(isValidAngram256Char("rat", "car")); // false
    }

}

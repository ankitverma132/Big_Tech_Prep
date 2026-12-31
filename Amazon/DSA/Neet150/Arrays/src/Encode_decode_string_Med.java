import java.util.ArrayList;
import java.util.List;
//Design an algorithm to encode a list of strings to a string. The encoded string is then sent over the network and is decoded back to the original list of strings.
//
//        Machine 1 (sender) has the function:
//
//String encode(List<String> strs) {
//    // ... your code
//    return encoded_string;
//}
//Machine 2 (receiver) has the function:
//
//List<String> decode(String encoded_string) {
//    // ... your code
//    return decoded_strs;
//}
//So Machine 1 does:
//
//String encoded_string = encode(strs);
//and Machine 2 does:
//
//List<String> decoded_strs = decode(encoded_string);
//decoded_strs in Machine 2 should be the same as the input strs in Machine 1.
//
//Implement the encode and decode methods.
//
//Example 1:
//
//Input: strs = ["Hello","World"]
//
//Output: ["Hello","World"]
//Explanation: One possible encoding is "5#Hello5#World", where each length tells the receiver how many characters to read after #. Any format that recovers the original list is valid.
//
//
//        Example 2:
//
//Input: strs = [""]
//
//Output: [""]
//
//Constraints:
//
//        0 <= strs.length < 100
//        0 <= strs[i].length < 200
//strs[i] contains any possible characters out of 256 valid ASCII characters.

public class Encode_decode_string_Med {
    public static String encode(List<String> strs) {
        StringBuilder ans = new StringBuilder();
        for (String s : strs) {
            ans.append(s.length()).append("#").append(s);
        }
        return ans.toString();
    }

    public static List<String> decode(String str) {

        ArrayList<String> list = new ArrayList<>();

        int i = 0;
        int k = 0;
        while(i<str.length()){
            if(str.charAt(i)=='#'){
                int length = Integer.parseInt(str.substring(k, i));

                int j = i+length+1;
                list.add(str.substring(i+1, j));
                i=j;
                k=j;
                continue;
            }
            i++;
        }
        return list;


    }
    public static void main(String[] args) {
        System.out.println(decode(encode(new ArrayList<>(List.of("I", "am", "5", "","Ankit")))));
        System.out.println(decode(encode(new ArrayList<>(List.of("#")))));
        System.out.println(decode(encode(new ArrayList<>(List.of("we","say",":","yes","!@#$%^&*()")))));
    }
}

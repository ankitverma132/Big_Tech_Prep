import java.util.ArrayList;
import java.util.List;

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

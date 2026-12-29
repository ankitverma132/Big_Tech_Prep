
import java.util.*;

public class Group_Angram_Med {

    public static boolean isAngram(String s, String t){
        if(s.length()!=t.length()) return false;
        int[] arr = new int[256];
        for(char c : s.toCharArray())
            arr[c]=arr[c]+1;
        for(char c : t.toCharArray())
            arr[c]=arr[c]-1;
        for(int n : arr)
            if(n!=0)
                return false;
        return true;
    }

    //Bruteforce
    public static List<ArrayList<String>> groupAnagrams(String[] strs) {
        boolean[] included = new boolean[strs.length];
        List<ArrayList<String>> list = new ArrayList<>();

        for(int i=0; i < strs.length; i++){
            if(!included[i]){
                ArrayList<String> list1 = new ArrayList<>();
                list1.add(strs[i]);
                list.add(list1);
                included[i]=true;
                for(int j=i+1; j < strs.length; j++){
                    if(isAngram(strs[i], strs[j]) && !included[j]){
                        list1.add(strs[j]);
                        included[j]=true;
                    }
                }
            }


        }
        return list;

    }

    public static String sortString(String str){
        char[] chars = str.toCharArray();
        Arrays.sort(chars);
        return Arrays.toString(chars);
    }

    //Bruteforce
    public static List<ArrayList<String>> groupAnagramsHashMap(String[] strs) {
        boolean[] included = new boolean[strs.length];
        List<ArrayList<String>> list = new ArrayList<>();

        Map<String, List<String>> map = new HashMap<>();

        for(String str : strs){
            //Sort string and make it key
            if(map.containsKey(sortString(str))){
                ArrayList<String> value = (ArrayList<String>) map.get(sortString(str));
                value.add(str);
                map.put(sortString(str), value);

            } else{
                ArrayList<String> pair = new ArrayList<>();
                pair.add(str);
                map.put(sortString(str), pair);
            }
        }


        for(Map.Entry<String, List<String>> entry : map.entrySet()){
            list.add((ArrayList<String>) entry.getValue());
        }

        return list;

    }



    public static void main(String[] args) {
        String[] strs1 = {"eat","tea","tan","ate","nat","bat"};
        String[] strs2 = {""};
        String[] strs3 = {"a"};
        System.out.println(groupAnagramsHashMap(strs1));
        System.out.println(groupAnagramsHashMap(strs2));
        System.out.println(groupAnagramsHashMap(strs3));
    }
}

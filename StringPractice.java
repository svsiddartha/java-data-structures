import javax.print.attribute.standard.PresentationDirection;
import java.util.*;
import java.io.*;
public class StringPractice {
    public static  void main(String[] args) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        try{
            String str1 = bufferedReader.readLine();
            //String str2 = bufferedReader.readLine();
            StringPractice stringPractice = new StringPractice();
            System.out.println(stringPractice.longest_word(str1));


        } catch(Exception e){
            e.printStackTrace();
        }
    }
    public String reverse(String str){
        String new_str = "";
        for(int i=0;i<str.length();i++){
            new_str = str.charAt(i)+new_str;
        }
        return new_str;
    }
    public boolean palindrome(String str){
        String new_str = "";
        for(int i=0;i<str.length();i++){
            new_str = str.charAt(i)+new_str;
        }
        return str.equals(new_str);
    }
    public String count_vowels_consonents(String str){
        int vowels = 0;
        int consonensts = 0;
        List<Character> list = new ArrayList<>();
        list.add('a');
        list.add('e');
        list.add('i');
        list.add('o');
        list.add('u');

        for(char ch : str.toCharArray()){
            if(ch == ' '){
                consonensts--;
            }
            char chr  = Character.toLowerCase(ch);
            if(list.contains(chr)){
                vowels++;
            }
        }
        consonensts = str.length()-vowels + consonensts;
        return "consonents - "+consonensts+" , vowels - "+vowels;
    }
    public void frequency(String str){
        Map<Character,Integer> map = new HashMap<>();
        for(char ch : str.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(Map.Entry<Character,Integer> et: map.entrySet()){
            System.out.println(et.getKey()+" "+et.getValue());
        }
    }
    public char non_repeating_char(String str){
        Map<Character,Integer> map = new HashMap<>();
        for(char ch : str.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(Map.Entry<Character,Integer> et:map.entrySet()){
            if(et.getValue() == 1){
                return et.getKey();
            }
        }
        return ' ';
    }
    public String removeing_duplicate_char(String str){
        Map<Character,Integer> map = new LinkedHashMap<>();
        for(char ch : str.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        String new_String = "";
        for(Map.Entry<Character,Integer> et: map.entrySet()){
            new_String = new_String + et.getKey();
        }
        return new_String;
    }
    public boolean check_Anagram(String a,String b){
        char[] ch1 = a.toCharArray();
        char[] ch2 = b.toCharArray();
        Arrays.sort(ch1);
        Arrays.sort(ch2);
        String new_1 = "";
        for(int i=0;i<ch1.length;i++){
            new_1 = new_1 + ch1[i];
        }
        String new_2 = "";
        for(int i=0;i<ch2.length;i++){
            new_2 = new_2 + ch2[i];
        }
        return new_1.equals(new_2);
    }
    public String reverse_words_in_string(String str){
        String[] str1 = str.strip().split("\\s+");
        String new_str = "";
        for(int i=0;i<str1.length;i++){
            new_str = str1[i]+" "+ new_str;
        }
        return new_str;
    }
    public String longest_word(String str){
        String str1[] = str.strip().split("\\s+");
        Map<String,Integer> map = new LinkedHashMap<>();
        for(String s : str1){
            map.put(s,s.length());
        }
        String max_length_word = "";
        int max_length = 0;
        for(Map.Entry<String,Integer> et: map.entrySet()){
            if(et.getValue() > max_length){
                max_length = et.getValue();
                max_length_word = et.getKey();
            }
        }
        return max_length_word;
    }
    public boolean check_rotate_arrays(String str1,String str2){
        List<Character> list = new ArrayList<>();
        for(char ch : str1.toCharArray()){
            list.add(ch);
        }
        for(int i=0;i<list.size();i++){
            char first = list.remove(0);
            list.add(first);
        }
        return false;
    }

}

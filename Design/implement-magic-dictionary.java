//Problem: https://leetcode.com/problems/implement-magic-dictionary/description/




import java.io.*;
import java.util.*;


class MagicDictionary {
    ArrayList<String> arr = new ArrayList<>();
    public MagicDictionary() {
        arr = new ArrayList<>();
    }
    
    public void buildDict(String[] dictionary) {
        for(int i=0; i<dictionary.length; i++) {
            if(!arr.contains(dictionary[i])) {
                arr.add(dictionary[i]);
            }
        }
    }
    
    public boolean search(String searchWord) {
        for(int i=0; i<arr.size(); i++) {
            String curr = arr.get(i);
            int diff = 0;
            if(curr.length()==searchWord.length()) {
                for(int j=0; j<curr.length(); j++) {
                    if(curr.charAt(j)!=searchWord.charAt(j)) {
                        diff++;
                    }
                }
                if(diff==1) {
                    return true;
                }
            }
        }
        return false;
    }
}

class Main {
    public static void main(String[] args) {
        MagicDictionary words = new MagicDictionary();
        String[] dictionary = {"hello", "leetcode"};
        words.buildDict(dictionary);
        System.out.println(words.search("hello"));
        System.out.println(words.search("hhllo"));
        System.out.println(words.search("hell"));
        System.out.println(words.search("leetcoded"));
        
        String[] dictionary1 = {"hello","hallo","leetcode"};
        words.buildDict(dictionary1);
        System.out.println(words.search("hello"));
        System.out.println(words.search("hhllo"));
        System.out.println(words.search("hell"));
        System.out.println(words.search("leetcoded"));
    }
}
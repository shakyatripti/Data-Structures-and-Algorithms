//Problem: https://leetcode.com/problems/map-sum-pairs/description/




import java.io.*;
import java.util.*;

class MapSum {
    HashMap<String, Integer> mp = new HashMap<>();
    ArrayList<String> arr = new ArrayList<>();
    public MapSum() {
        mp = new HashMap<>();
    }
    
    public void insert(String key, int val) {
        mp.put(key, val);
        if(!arr.contains(key)) {
            arr.add(key);
        }
    }
    
    public int sum(String prefix) {
        int len = prefix.length(), total=0;
        for(int i=0; i<arr.size(); i++) {
            String curr = arr.get(i);
            int size = Math.min(curr.length(), len);
            String substr = curr.substring(0, size);
            if(substr.equals(prefix)) {
                total+=mp.get(curr);
            }
        }
        return total;
    }
}

class Main {
    public static void main(String[] args) {
        MapSum map = new MapSum();
        map.insert("apple", 3);
        System.out.println(map.sum("ap"));
        map.insert("app", 2);
        System.out.println(map.sum("ap"));
    }
}
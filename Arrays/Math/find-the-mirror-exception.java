//Problem: https://leetcode.com/problems/find-the-mirror-exception/description/





import java.io.*;
import java.util.*;


class MirrorException {
    public int findValue (int[] nums) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0; i<nums.length; i++) {
            if(!arr.contains(nums[i])) {
                arr.add(nums[i]);
            }
        }

        for(int i=0; i<arr.size(); i++) {
            int rev = findReverse(arr.get(i));
            if(!arr.contains(rev)) {
                return arr.get(i);
            }
        }
        return -1;
    }

    public int findReverse(int n) {
        String str = new String();
        while(n!=0) {
            int r = n%10;
            str+=r;
            n = n/10;
        }
        return Integer.valueOf(str);
    }
}

class Main {
    public static void main(String[] args) {
        MirrorException arr = new MirrorException();
        int[] nums = {19,18,18,18,91};
        System.out.println(arr.findValue(nums));
        
        int[] nums1 = {7};
        System.out.println(arr.findValue(nums1));
    }
}
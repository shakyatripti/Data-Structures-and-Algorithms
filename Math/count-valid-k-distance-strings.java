//Problem: https://leetcode.com/problems/count-valid-k-distance-strings/description/




import java.io.*;
import java.util.*;

class KDistanceStrings {
    public int countValidStrings(int n, int k) {
        long mod = 1000000007, ans = 1;
        for(int i=0; i<k; i++) {
            ans = (ans * 26) % mod;
        }

        for(int i=k; i<n; i++) {
            ans = (ans * 25) % mod;
        }
        return (int) (ans);
    }
}

class Main {
    public static void main(String[] args) {
        KDistanceStrings str = new KDistanceStrings();
        System.out.println(str.countValidStrings(3,1));
        System.out.println(str.countValidStrings(3,2));
        System.out.println(str.countValidStrings(7,4));
        System.out.println(str.countValidStrings(60,35));
    }
}
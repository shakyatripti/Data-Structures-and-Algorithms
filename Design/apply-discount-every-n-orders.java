//Problem: https://leetcode.com/problems/apply-discount-every-n-orders/description/





import java.io.*;
import java.util.*;


class Cashier {
    HashMap<Integer, Integer> mp = new HashMap<>();
    int m=0, count=1;
    double disc = 0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        m=n;
        disc=(double) (100 - discount)/100;
        for(int i=0; i<products.length; i++) {
            mp.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double total = 0;
        for(int i=0; i<product.length; i++) {
            total+=mp.get(product[i]) * amount[i];
        }
        if(count%m==0) {
            total = total * disc;
        }
        count++;
        return total;
    }
}

class Main {
    public static void main(String[] args) {
        int[] products = {1,2,3,4,5,6,7};
        int[] prices = {100,200,300,400,300,200,100};
        Cashier customer = new Cashier(3,50,products, prices);
        
        int[] product = {1,2};
        int[] amount = {1,2};
        System.out.println(customer.getBill(product, amount));
        
        int[] product1 = {3,7};
        int[] amount1 = {10,10};
        System.out.println(customer.getBill(product1, amount1));
        
        int[] product2 = {1,2,3,4,5,6,7};
        int[] amount2 = {1,1,1,1,1,1,1};
        System.out.println(customer.getBill(product2, amount2));
        
        int[] product3 = {4};
        int[] amount3 = {10};
        System.out.println(customer.getBill(product3, amount3));
        
        int[] product4 = {7,3};
        int[] amount4 = {10,10};
        System.out.println(customer.getBill(product4, amount4));
        
        int[] product5 = {7,5,3,1,6,4,2};
        int[] amount5 = {10,10,10,9,9,9,7};
        System.out.println(customer.getBill(product5, amount5));
        
        int[] product6 = {2,3,5};
        int[] amount6 = {5,3,2};
        System.out.println(customer.getBill(product6, amount6));
    }
}
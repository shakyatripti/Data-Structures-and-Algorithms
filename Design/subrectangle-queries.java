//Problem: https://leetcode.com/problems/subrectangle-queries/description/




import java.io.*;
import java.util.*;


class SubrectangleQueries {
    int[][] mat;
    public SubrectangleQueries(int[][] rectangle) {
        int m=rectangle.length, n=rectangle[0].length;
        mat = new int[m][n];
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                mat[i][j] = rectangle[i][j];
            }
        }
    }
    
    public void updateSubrectangle(int row1, int col1, int row2, int col2, int newValue) {
        for(int i=row1; i<=row2; i++) {
            for(int j=col1; j<=col2; j++) {
                mat[i][j] = newValue;
            }
        }
    }
    
    public int getValue(int row, int col) {
        return mat[row][col];
    }
}

class Main {
    public static void main(String[] args) {
        int[][] rectangle = {{1,2,1},{4,3,4},{3,2,1},{1,1,1}};
        SubrectangleQueries matrix = new SubrectangleQueries(rectangle);
        System.out.println(matrix.getValue(0,2));
        matrix.updateSubrectangle(0,0,3,2,5);
        System.out.println(matrix.getValue(0,2));
        System.out.println(matrix.getValue(3,1));
        matrix.updateSubrectangle(3,0,3,2,10);
        System.out.println(matrix.getValue(3,1));
        System.out.println(matrix.getValue(0,2));
        
        int[][] rectangle1 = {{1,1,1},{2,2,2},{3,3,3}};
        SubrectangleQueries matrix1 = new SubrectangleQueries(rectangle1);
        System.out.println(matrix1.getValue(0,0));
        matrix1.updateSubrectangle(0,0,2,2,100);
        System.out.println(matrix1.getValue(0,0));
        System.out.println(matrix1.getValue(2,2));
        matrix1.updateSubrectangle(1,1,2,2,20);
        System.out.println(matrix1.getValue(2,2));
    }
}
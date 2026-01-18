package org.codeadapterx.dsa.array;

public class PrintAllSubArray {
    //TC: O(n^3)
    private static void printSubArrays(int[] arr) {
        int len = arr.length;

        for(int i = 0; i < len; i++) {
            for(int j = i; j < len; j++) {
                for(int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }
        }
    }
    public static void main(String[] args) {
        printSubArrays(new int[] {1,2,3});
    }
}

package org.codeadapterx.dsa.array;

public class PrintAllPrefix {
    // TC: O(N^2)
    private static void printAllPrefix(int[] arr) {
        int len = arr.length;

        for(int i = 0; i < len; i++) {
            for(int j = 0; j <= i; j++) {
                System.out.print(arr[j] + " ");
            }
            System.out.println();
        }
    }

    // O(N^2)
    private static void printAllPrefixSum(int[] arr) {
        int len = arr.length;

        for(int i = 0; i < len; i++) {
            int sum = 0;
            for(int j = 0; j <= i; j++) {
                sum = sum + arr[j];
            }
            System.out.print(sum + " ");
        }
    }

    // TC: O(N)
    private static void printAllPrefixSumOptimised(int[] arr) {
        int len = arr.length;
        int sum = 0;
        System.out.println();
        for(int i = 0; i < len; i++) {
            sum = sum + arr[i];
            System.out.print(sum + " ");
        }
    }

    public static void main(String[] args) {
        printAllPrefix(new int[] {1, 2, 3, 4});
        printAllPrefixSum(new int[] {1, 2, 3, 4});
        printAllPrefixSumOptimised(new int[] {1, 2, 3, 4});
    }
}



package org.codeadapterx.dsa.array;

public class PrintAllSubArraySum {
    // TC: O(n^3)
    private static void printAllSubArraySum(int[] arr) {
        int len = arr.length;

        for(int i = 0; i < len; i++) {
            for(int j = i; j < len; j++) {
                int sum = 0;
                for(int k = i; k <= j; k++) {
                    sum = sum + arr[k];

                }
                System.out.print(sum + " ");
            }
        }
    }

    //O(n^2)
    private static void printAllSubArraySumOptimised(int[] arr) {
        int len = arr.length;

        for(int i = 0; i < len; i++) {
            int sum = 0;
            for(int j = i; j < len; j++) {
                sum = sum + arr[j];
                System.out.print(sum + " ");
            }
        }
    }

    public static void main(String[] args) {
        printAllSubArraySumOptimised(new int[] {1, 2, 3});
    }
}

package org.codeadapterx.dsa.array;

public class PrintAllSubArrayWithLengthK {
    private static void printAllSubArrayWithLengthK(int[] arr, int k) {
        int len = arr.length;

        // TC: O(N^2)
        for(int i = 0; i < len; i++) {
            for(int j = i; j < len; j++) {
                int n = j - i + 1;
                if(n == k) {
                    for(int p = i; p <= j; p++) {
                        System.out.print(arr[p] + " ");
                    }
                    System.out.println();
                }
            }
        }
    }

    /*
    As there is an window we must need to think about sliding window
    Where we can print all subarray in linear time
    TC: O(n^2)
     */
    private static void printAllSubArrayWithLengthKOptimised(int[] arr, int k) {
        int len = arr.length;

        // TC: O(N)
        for(int i = 0; i <= len - k; i++) {
            for(int j = i; j < i + k; j++) {
                System.out.print(arr[j] + " ");
            }
            System.out.println();
        }
    }

    private static void printSumOfAllSubArrayWithLengthK(int[] arr, int k) {
        int len = arr.length;

        int window = len - k;
        for(int i = 0; i <= window; i++) {
            int sum = 0;
            for(int j = i; j < i + k; j++) {
                sum = sum + arr[j];
            }
            System.out.print(sum + " ");
        }
    }

    private static void printSumOfAllSubArrayWithLengthKOptimised(int[] arr, int k) {
        int len = arr.length;

        int window = len - k;
        for(int i = 0; i <= window; i++) {
            int sum = 0;
            for(int j = i; j < i + k; j++) {
                sum = sum + arr[j];
            }
            System.out.print(sum + " ");
        }
    }

    public static void main(String[] args) {
        printAllSubArrayWithLengthK(new int[] {1, 2, 3, 4, 5}, 2);
        printAllSubArrayWithLengthKOptimised(new int[] {1, 2, 3, 4, 5}, 2);
        printSumOfAllSubArrayWithLengthK(new int[] {1, 2, 3, 4, 5}, 2);
        printSumOfAllSubArrayWithLengthKOptimised(new int[] {1, 2, 3, 4, 5}, 2);
    }
}

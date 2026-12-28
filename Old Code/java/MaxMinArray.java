public class MaxMinArray {
    public static void main(String[] args) {
        int[] arr = {10, 50, 20, 5, 80, 30};

        int max = arr[0];
        int min = arr[0];

        for (int num : arr) {
            if (num > max) {
                max = num;
            }

            if (num < min) {
                min = num;
            }
        }

        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
}

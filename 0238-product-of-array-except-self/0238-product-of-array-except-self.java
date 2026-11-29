class Solution {
    public int[] productExceptSelf(int[] arr) {
                int[] result = new int[arr.length];

        // Calculate product of elements on the left
        int product = 1;

        for (int i = 0; i < arr.length; i++) {
            result[i] = product;
            product = product * arr[i];
        }

        // Multiply by product of elements on the right
        product = 1;

        for (int i = arr.length - 1; i >= 0; i--) {
            result[i] = result[i] * product;
            product = product * arr[i];
        }

        return result;

    }
}
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int maxVal = 0;
        for (int num : nums2) {
            if (num > maxVal) {
                maxVal = num;
            }
        }

        int[] nextGreater = new int[maxVal + 1];
        Arrays.fill(nextGreater, -1);

        Stack<Integer> stack = new Stack<>();
        for (int i = nums2.length - 1; i >= 0; i--) {
            int num = nums2[i];
            while (!stack.isEmpty() && stack.peek() <= num) {
                stack.pop();
            }
            if (!stack.isEmpty()) {
                nextGreater[num] = stack.peek();
            }
            stack.push(num);
        }

        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            result[i] = (nums1[i] <= maxVal) ? nextGreater[nums1[i]] : -1;
        }
        return result;
    }
}

class Solution {
    public int[] plusOne(int[] digits) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int carry = 1;
        for (int i = digits.length - 1; i >= 0; i--) {
            int digit = digits[i] + carry;
            if (digit == 10) {
                carry = 1;
                stack.push(0);
            } else {
                carry = 0;
                stack.push(digit);
            }
        }
        if (carry == 1) {
            stack.push(1);
        }
        int size = stack.size();
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = stack.pop();
        }
        return result;
    }
}

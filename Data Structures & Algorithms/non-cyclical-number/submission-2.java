class Solution {
    public boolean isHappy(int n) {
        Set<Integer> set = new HashSet<>();
        while (n != 1) {
            if (set.contains(n)) {
                return false;
            }
            set.add(n);
            int next = 0;
            while (n > 0) {
                int digit = n % 10;
                next += digit * digit;
                n = n / 10;
            }
            n = next;
        }
        return true;
    }
}

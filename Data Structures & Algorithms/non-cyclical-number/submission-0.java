class Solution {
    public boolean isHappy(int n) {
        int sum = 0;
        int prev = 0;

        for (int i = 0; i < 100; i++) {
            sum = 0;

            while (n > 0) {
                int digit = n % 10;
                sum += digit * digit;
                n /= 10;
            }

            if (sum == 1) {
                return true;
            }

            if (sum == prev) {
                return false;
            }

            prev = sum;
            n = sum;
        }
        return false;
    }
}
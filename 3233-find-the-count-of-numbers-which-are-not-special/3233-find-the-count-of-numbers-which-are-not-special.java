class Solution {
    public int nonSpecialCount(int l, int r) {

        int count = 0;

        for (int i = 2; i * i <= r; i++) {

            if (isPrime(i)) {
                int square = i * i;

                if (square >= l && square <= r) {
                    count++;
                }
            }
        }

        return (r - l + 1) - count;
    }

    public boolean isPrime(int n) {

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}
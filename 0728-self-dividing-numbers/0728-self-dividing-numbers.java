
class Solution {

    boolean checkDivision(int num) {
        int ans = num;

        while (num > 0) {
            int rem = num % 10;

            if (rem == 0 || ans % rem != 0) {
                return false;
            }

            num /= 10;
        }

        return true;
    }

    public List<Integer> selfDividingNumbers(int left, int right) {

        List<Integer> list = new ArrayList<>();

        while (left <= right) {

            if (checkDivision(left)) {
                list.add(left);
            }

            left++;
        }

        return list;
    }
}

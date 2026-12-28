class Solution {
    int sum = 0;

    public int subsetXORSum(int[] nums) {
        find(nums, 0, 0);
        return sum;
    }

    void find(int[] nums, int index, int xor) {

        if (index == nums.length) {
            sum += xor;
            return;
        }

        // Include element
        find(nums, index + 1, xor ^ nums[index]);

        // Exclude element
        find(nums, index + 1, xor);
    }
}
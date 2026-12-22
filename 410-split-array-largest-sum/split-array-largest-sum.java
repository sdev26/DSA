class Solution {
     public int splitArray(int[] nums, int k) {

        int left = 0, right = 0;

        for (int num : nums) {
            left = Math.max(left, num);
            right += num;
        }

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (isPossible(nums, k, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    private boolean isPossible(int[] nums, int k, int maxSum) {

        int count = 1;
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {

            if (sum + nums[i] <= maxSum) {
                sum += nums[i];
            } else {
                count++;
                sum = nums[i];
            }
        }

        return count <= k;
    }
}
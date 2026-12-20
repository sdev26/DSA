class Solution {
    public int maxProduct(int[] nums) {
        int negativeProduct=1;
        int positiveProduct=1;
        int ans=nums[0];
        for(int i=0;i<nums.length;i++){
            int tempNeg=negativeProduct;
            int tempPos=positiveProduct;
            negativeProduct=Math.min(nums[i],Math.min(nums[i]*tempNeg,nums[i]*tempPos));
            positiveProduct=Math.max(nums[i],Math.max(nums[i]*tempNeg,nums[i]*tempPos));
            ans=Math.max(ans,Math.max(negativeProduct,positiveProduct));
        }
        return ans;
    }
}
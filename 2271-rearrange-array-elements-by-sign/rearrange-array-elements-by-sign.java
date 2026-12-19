class Solution {
    public int[] rearrangeArray(int[] nums) {
        int positive=0,negative=0,n=nums.length;
        int pos[]=new int[n/2];
        int neg[]=new int[n/2];
        for(int i:nums){
            if(i<0){
                neg[negative]=i;negative++;
            }
            else
                {pos[positive]=i;positive++;}
        }
        int i=0;positive=0;negative=0;
        while(i<n){
            nums[i]=pos[positive];i++;positive++;
            nums[i]=neg[negative];i++;negative++;
        }
        return nums;
    }
}
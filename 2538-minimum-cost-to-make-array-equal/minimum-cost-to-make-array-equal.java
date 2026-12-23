class Solution {
    class Pair{
        int num,cost;
        Pair(int num,int cost){
            this.num=num;
            this.cost=cost;
        }
    }
    public long minCost(int[] nums, int[] cost) {
        int n=nums.length;
        Pair pair[]=new Pair[n];        long totalCost=0;
        for(int i=0;i<n;i++){
            pair[i]=new Pair(nums[i],cost[i]);
            totalCost+=cost[i];
        }

        
        Arrays.sort(pair,(a,b)->Integer.compare(a.num,b.num));
        int target=0;long prefixCost=0;
        for(int i=0;i<nums.length;i++){
            prefixCost+=pair[i].cost;
            if(prefixCost>=(totalCost+1)/2){
                target=pair[i].num;break;
            }
        }
        long ans =0;
        for(int i=0;i<n;i++){
            ans+=Math.abs((long)pair[i].num-target)*pair[i].cost;
        }
        return ans;
    }
}
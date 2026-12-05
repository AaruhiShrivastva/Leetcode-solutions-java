class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int l=nums.length;

        int diff=Integer.MAX_VALUE;
        int cl=target;
        for(int i=0; i<l-2; i++){
            if(i>0 && nums[i]==nums[i-1])continue;

            int s=i+1;
            int e=l-1;
            while(s<e){
                int tsum=nums[i]+nums[s]+nums[e];
                int min=Math.min(target, tsum);
                int max=Math.max(target,tsum);
                int diff2=Math.abs(max-min);
                if(diff2<diff){
                    cl=tsum;
                    diff=diff2;

                    // while(s<e && nums[s]==nums[s+1])s++;
                    // while(s<e && nums[e]==nums[e-1])e--;
                    
                    if(tsum<target)s++;
                    else e--;
                }
                else if(tsum<target)s++;
                else e--;

            }

        }
        return cl;
    }
}
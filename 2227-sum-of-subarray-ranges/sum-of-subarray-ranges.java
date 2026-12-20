class Solution {
    public long subArrayRanges(int[] nums) {
        int l=nums.length;
        long tr=0;
        for(int i=0; i<l; i++){
            int max=nums[i];
            int min=nums[i];
            for(int j=i; j<l; j++){
                max=Math.max(max, nums[j]);
                min=Math.min(min, nums[j]);
                tr+=max-min;
            }
        }
        return tr;
    }
}
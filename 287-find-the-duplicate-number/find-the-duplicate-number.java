class Solution {
    public int findDuplicate(int[] nums) {
        int l=nums.length;
        int freq[]=new int[l];
        for(int i=0; i<l; i++){
            freq[nums[i]]++;
            if(freq[nums[i]]==2)return nums[i];
        }

        return 0;
    }
}
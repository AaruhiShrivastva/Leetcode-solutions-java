class Solution {
    public int[] getConcatenation(int[] nums) {
        int l=nums.length;
        int nums2[]=new int[2*l];
        for(int i=0; i<l; i++){
            nums2[i]=
            nums2[i+l]=nums[i];
        }
        return nums2;
    }
}
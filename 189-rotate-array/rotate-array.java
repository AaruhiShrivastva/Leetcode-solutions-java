class Solution {
    public void rotate(int[] nums, int k) {
        int l=nums.length;

         if (l <= 1) {
            return;
        }

        k = k % l;

        for(int i=0; i<l/2; i++){
            int temp=nums[i];
            nums[i]=nums[l-1-i];
            nums[l-1-i]=temp;
        }
        for(int i=0; i<k/2; i++){
            int temp=nums[i];
            nums[i]=nums[k-1-i];
            nums[k-1-i]=temp;
        }
        for(int i=0; i<(l-k)/2; i++){
            int temp=nums[l-1-i];
            nums[l-1-i]=nums[k+i];
            nums[k+i]=temp;
        }
    }
}
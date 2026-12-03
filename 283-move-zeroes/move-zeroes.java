class Solution {
    public void moveZeroes(int[] nums) {
        int l=nums.length;
        for(int i=l-1; i>=0; i--){
            if(nums[i]==0){
                for(int j=i; j<l-1; j++){
                    int temp=nums[j+1];
                    nums[j+1]=nums[j];
                    nums[j]=temp;
                }
            }

        }
    }
}
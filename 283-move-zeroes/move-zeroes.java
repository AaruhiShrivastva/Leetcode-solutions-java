class Solution {
    public void moveZeroes(int[] nums) {
        int l=nums.length;
        // for(int i=l-1; i>=0; i--){
        //     if(nums[i]==0){
        //         for(int j=i; j<l-1; j++){
        //             int temp=nums[j+1];
        //             nums[j+1]=nums[j];
        //             nums[j]=temp;
        //         }
        //     }
        // }

        int j=0;
        for(int i=0; i<l; i++){
            if(nums[i]!=0){
                int temp=nums[i];
                nums[i]=0;
                nums[j]=temp;
                j++;
            }
        }
    }
}
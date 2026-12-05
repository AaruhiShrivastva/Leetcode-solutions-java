class Solution {
    public void sortColors(int[] nums) {
        
        int l=nums.length;
        // int freq[]=new int[3];
        // for(int i=0; i<l; i++){
        //     freq[nums[i]]++;
        // }
        // int k=0;
        // for(int i=0; i<freq.length; i++){
        //     while(freq[i]!=0){
        //         nums[k]=i;
        //         k++;
        //         freq[i]--;
        //     }
        // }

        //method 2

        int low=0;
        int mid=0;
        int high=l-1;

        while(mid<=high){
            if(nums[mid]==0){
                int temp=nums[low];
                nums[low]=nums[mid];
                nums[mid]=temp;
                low++;
                mid++;
            }
            else if(nums[mid]==1){
                mid++;
            }
            else if(nums[mid]==2){
                int temp=nums[high];
                nums[high]=nums[mid];
                nums[mid]=temp;
                high--;
            }
        }


    }
}
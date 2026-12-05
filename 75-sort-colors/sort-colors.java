class Solution {
    public void sortColors(int[] nums) {
        // Arrays.sort(nums);
        int l=nums.length;
        int freq[]=new int[3];
        for(int i=0; i<l; i++){
            freq[nums[i]]++;
        }
        int k=0;
        for(int i=0; i<freq.length; i++){
            while(freq[i]!=0){
                nums[k]=i;
                k++;
                freq[i]--;
            }
        }
    }
}
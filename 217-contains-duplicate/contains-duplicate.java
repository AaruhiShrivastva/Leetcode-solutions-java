class Solution {
    public boolean containsDuplicate(int[] nums) {
        // HashMap<Integer,Integer> map = new HashMap<>();
        // int l=nums.length;
        // for(int i=0; i<l; i++){
        //     if(!map.containsKey(nums[i])){
        //         map.put(nums[i],1);
        //     }
        //     else{
        //         return true;
        //     }
        // }
        // return false;
        
        // Arrays.sort(nums);
        // int l=nums.length;
        // int freq[]=new int[nums[l-1]+1];
        // for(int i=0; i<l; i++){
        //     freq[nums[i]]++;
        // }
        // Arrays.sort(freq);
        // if(freq[l-1]>1)return true;
        // return false;

        Arrays.sort(nums);
        int l=nums.length;
        int temp=nums[0];
        for(int i=1; i<l; i++){
            if(temp==nums[i])return true;
            else{
                temp=nums[i];
            }
        }
        return false;



    }
}
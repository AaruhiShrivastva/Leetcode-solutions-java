class Solution {
    public int findKthLargest(int[] nums, int k) {
        // Arrays.sort(nums);
        // int l=nums.length;
        // return nums[l-k];

        // int l=nums.length;

        // for(int i=0; i<l; i++){
        //     boolean swap=false;
        //     for(int j=0; j<l-1-i; j++){
        //         if(nums[j]>nums[j+1]){
        //             int temp=nums[j];
        //             nums[j]=nums[j+1];
        //             nums[j+1]=temp;
        //             swap=true;
        //         }
        //     }
        //     if(k-1==i){
        //         return nums[l-k];
        //     }
        //     if(!swap)break;
        // }

        // return nums[l-k];

        //method-2
        int max=nums[0];
        int min=nums[0];
        for(int n: nums){
            if(max<n)max=n;
            else if(min>n)min=n;
        }

        int freq[]=new int[max-min+1];
        for(int n: nums){
            freq[n-min]++;
        }

        for(int i=freq.length-1; i>=0; i--){
            k-=freq[i];
            if(k<=0){
                return i+min;
            }
        }
        return -1;


        //method-3

    //     int l=nums.length;
    //     int low=0;
    //     int high=l-1;
    //     k=l-k;
    //     while(low<=high){
    //         int p=findKlargest(nums, low, high);

    //         if(p==k){
    //             return nums[p];
    //         }
    //         else if(p<k)low=p+1;
    //         else high=p-1;;
    //     }
    //     return -1;
    // }

    //      int findKlargest(int[] nums, int l, int h){
    //         int pivot=nums[h];
    //         int i=l;
    //         for(int j=l; j<h; j++){
    //             if(nums[j]<=pivot){
    //                 int temp=nums[i];
    //                 nums[i]=nums[j];
    //                 nums[j]=temp;
    //                 i++;
    //             }

    //         }

    //         int temp=nums[i];
    //         nums[i]=nums[h];
    //         nums[h]=temp;

    //         return i;
        }

}
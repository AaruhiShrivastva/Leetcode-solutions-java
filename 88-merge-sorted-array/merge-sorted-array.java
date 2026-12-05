class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        for(int i=0; i<nums2.length; i++){
            nums1[i+m]=nums2[i];
        }

        int l=nums1.length;

        for(int i=0; i<l-1; i++){
            boolean swap=false;
            for(int j=0; j<l-1-i; j++){
                if(nums1[j]>nums1[j+1]){
                    int temp=nums1[j];
                    nums1[j]=nums1[j+1];
                    nums1[j+1]=temp;
                    swap=true;
                }
            }
            if(!swap)break;
        }
    }
}
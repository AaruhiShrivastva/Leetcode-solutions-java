class Solution {
    public int maxArea(int[] h) {
        int l=h.length;
        int s=0;
        int e=l-1;
        int ar=0;
        while(s<e){
            int h_min=Math.min(h[s], h[e]);
            int a1=h_min * (e-s);
            ar= Math.max(ar, a1);
            while(s<e && h[s]<=h_min)s++;
            while(s<e && h[e]<=h_min) e--;
        }

        return ar;
    }
}
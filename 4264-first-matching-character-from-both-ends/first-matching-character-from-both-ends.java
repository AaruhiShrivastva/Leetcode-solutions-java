class Solution {
    public int firstMatchingIndex(String s) {
        int l=s.length();
        int st=0;
        int e=l-1;
        while(st<=e){
            if(s.charAt(st)==s.charAt(e))return st;
            st++;
            e--;
        }
        return -1;
    }
}
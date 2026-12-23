class Solution {
    public void rotate(int[][] matrix) {
        int l=matrix.length;
        
        for(int i=0; i<l; i++){
            for(int j=i+1; j<l; j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
                
            }
        }

        for(int i=0; i<l; i++){
            // reverse(matrix[i].begin(), matrix[i].end());
            int j=0, k=l-1;
            while(j<k){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[i][k];
                matrix[i][k]=temp;

                j++;
                k--;
            }
        }

    }
}
class Solution {
    public int maxi(int[][] matrix,int col){
        int ind=0;
        int max=-1;
        for(int i=0;i<matrix.length;i++){
            if(matrix[i][col]>max){
                max=matrix[i][col];
                ind=i;
            }
        }
        return ind;
    }
    public int[] findPeakGrid(int[][] mat) {
        int m=mat[0].length;
        int low=0;
        int high=mat[0].length-1;
        int[] result=new int[2];
        result[0]=-1;
        result[1]=-1;
        while(low<=high){
            int mid=(low+high)/2;
            int row=maxi(mat,mid);
            int left=mid-1>=0?mat[row][mid-1]:-1;
            int right=mid+1<m?mat[row][mid+1]:-1;
            if(mat[row][mid]>left&&mat[row][mid]>right){
                result[0]=row;
        result[1]=mid;
                return result;
            }
            else if(mat[row][mid]<left){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return result;
        
    }
}
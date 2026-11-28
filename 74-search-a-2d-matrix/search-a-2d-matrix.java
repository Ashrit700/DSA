class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n=matrix.length;
        int m=matrix[0].length;
        int low=0;
        int high=n*m-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            int ind=mid/m;
            int ind2=mid%m;
            if(matrix[ind][ind2]==target){
                return true;
            }
            else if(matrix[ind][ind2]<target){
                low=mid+1;
            }
            else if(matrix[ind][ind2]>target){
                high=mid-1;
            }
        }

        return false;
    }
}
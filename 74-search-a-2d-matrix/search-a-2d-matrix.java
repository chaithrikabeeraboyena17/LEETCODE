class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length;
        int n=matrix[0].length;
        
        int l=0;
        int r=(n*m)-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            int midvalue=matrix[mid/n][mid%n];
            if(midvalue==target){
                return true;
            }
            else if(midvalue>target){
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return false;
    }
}
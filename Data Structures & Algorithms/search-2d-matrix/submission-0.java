class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int arr[]=new int[matrix.length*matrix[0].length];
        int k=0;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(k<matrix.length*matrix[0].length){
                    arr[k]=matrix[i][j];
                    k++;
                }
            }
        }
        int l=0;
        int r=arr.length-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(arr[mid]==target){
                return true;
            }else if(arr[mid]<target){
                l=mid+1;
            }else{
                r=mid-1;
            }
        }
        return false;
    }
}

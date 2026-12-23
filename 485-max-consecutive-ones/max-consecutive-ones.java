class Solution {
    public int findMaxConsecutiveOnes(int[] arr) {
        int count=0;
        int maxi=0;
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]==1){
                count++;
                maxi=Math.max(count,maxi);
            }
            else{
                count=0;
            }
        }
        return maxi;
    }
}
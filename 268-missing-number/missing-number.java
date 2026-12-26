class Solution {
    public int sum(int arr[]){
            int sum=0;
            for(int i=0;i<arr.length;i++){
                sum+=arr[i];
            }
            return sum;
        }
        public int missingNumber(int[] arr) {
            int s1=(arr.length*(arr.length+1))/2;
            return s1-sum(arr);
    }
}
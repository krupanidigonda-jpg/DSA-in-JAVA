class Solution {
    public void rotate(int[] arr, int k) {
        
        k = k % arr.length;
        
        int res[]=new int[arr.length];
        int st=arr.length-k;
        int j=0;
        
        for(int i=st;i<arr.length;i++){
            res[j]=arr[i];
            j++;
        }
        
        j=0;
        for(int i=k;i<arr.length;i++){
            res[i]=arr[j];
            j++;
        }

        for(int i=0;i<res.length;i++){
            arr[i]=res[i];
        }
    }
}
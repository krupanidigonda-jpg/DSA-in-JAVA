class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String ,Integer>hs=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            String s=arr[i];
            hs.put(s,hs.getOrDefault(s,0)+1);
        }
        String ans="";
        for(int i=0;i<arr.length;i++){
            if(hs.get(arr[i])==1){
                k--;
            }
            if(k==0){
                ans=arr[i];
                break;
            }
        }
    return ans;
    }
}
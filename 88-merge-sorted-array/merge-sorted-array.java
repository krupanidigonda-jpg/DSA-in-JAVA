class Solution {
    public void merge(int[] a, int m, int[] b, int n) {
        int i=0;
        int j=0;
        ArrayList<Integer> arr=new ArrayList<>();

        while(i<m && j<n){
            if(a[i]<=b[j]){
                arr.add(a[i]);
                i++;
            }
            else{
                arr.add(b[j]);
                j++;
            }
        }

        while(i<m){
            arr.add(a[i]);
            i++;
        }

        while(j<n){
            arr.add(b[j]);
            j++;
        }

        for(int k=0;k<arr.size();k++){
            a[k]=arr.get(k);
        }
    }
}
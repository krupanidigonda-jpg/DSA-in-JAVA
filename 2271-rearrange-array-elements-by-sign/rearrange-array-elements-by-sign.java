class Solution {
    public int[] rearrangeArray(int[] arr) {
        ArrayList<Integer>pos=new ArrayList<>();
		ArrayList<Integer>neg=new ArrayList<>();
		for(int i=0;i<arr.length;i++){
		    if(arr[i]>0){
		        pos.add(arr[i]);
		    }
		    else{
		        neg.add(arr[i]);
		    }
		}
		int j=0;
		for(int i=0;i<arr.length;i+=2){
		    arr[i]=pos.get(j);
		    arr[i+1]=neg.get(j);
		    j++;
		    
		}

        return arr;
    }
}
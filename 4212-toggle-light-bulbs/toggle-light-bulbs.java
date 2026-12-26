class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int res[]=new int[100];
        ArrayList<Integer>fres=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            res[bulbs.get(i)-1]++;
        }
        for(int i=0;i<res.length;i++){
            if(res[i]%2!=0){
                fres.add(i+1);
            }
        }
        return fres;
    }
}
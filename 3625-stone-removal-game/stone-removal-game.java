class Solution {
    public boolean canAliceWin(int n) {
      if(n<10){
        return false;
      }
        int i=10;
        int rem=n;
        int turn=0;
       while(rem>=i){
            rem=rem-i;
            i--;
            turn++;
       }
        if(turn%2!=0){
            return true;
        }
        return false;
    }
}

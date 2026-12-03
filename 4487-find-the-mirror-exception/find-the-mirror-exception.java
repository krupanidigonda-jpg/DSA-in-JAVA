class Solution {

    public static int reverse(int digit){
        int rem=0;
        int rev=0;
        while(digit>0){
            rem=digit%10;
            rev=(rev*10)+rem;
            digit=digit/10;
        }
        return rev;
    }

    public int findMirrorException(int[] nums) {
        HashSet<Integer>hs=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            hs.add(nums[i]);
        }
        for(int i:hs){
            if(!hs.contains(reverse(i))){
                return i;
            }
        }
        return -1;
    }
}
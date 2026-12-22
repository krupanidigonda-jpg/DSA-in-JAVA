class Solution {
    public int minDeletion(String s, int k) {
        int countarr[] = new int[26];

        for (int i = 0; i < s.length(); i++) {
            countarr[s.charAt(i) - 'a']++;
        }

        Arrays.sort(countarr);

        int distinct = 0;

        for (int i = 0; i < 26; i++) {
            if (countarr[i] > 0) {
                distinct++;
            }
        }

        int d = distinct - k;

        if (d <= 0) {
            return 0;
        }

        int sum = 0;

        for (int i = 0; i < 26 && d > 0; i++) {
            if (countarr[i] > 0) {
                sum += countarr[i];
                d--;
            }
        }

        return sum;
    }
}
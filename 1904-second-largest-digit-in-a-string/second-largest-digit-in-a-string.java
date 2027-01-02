class Solution {
    public int secondHighest(String s) {
        int n = s.length();

        ArrayList<Integer> arr = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (Character.isDigit(s.charAt(i))) {
                arr.add(s.charAt(i) - '0');
            }
        }

        if (arr.size() == 0) {
            return -1;
        }

        Collections.sort(arr);

        int max = arr.get(arr.size() - 1);
        int ans = -1;   // If no second largest exists

        for (int i = arr.size() - 1; i >= 0; i--) {
            if (arr.get(i) == max) {
                continue;
            } else {
                ans = arr.get(i);
                break;
            }
        }

        return ans;
        }
    }
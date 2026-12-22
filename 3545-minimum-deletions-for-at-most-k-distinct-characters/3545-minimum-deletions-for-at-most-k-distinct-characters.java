class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int distinct = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        int[] arr = new int[distinct];
        int j = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                arr[j++] = freq[i];
            }
        }

        java.util.Arrays.sort(arr);

        int deletions = 0;

        for (int i = 0; i < distinct - k; i++) {
            deletions += arr[i];
        }

        return deletions;
    }
}
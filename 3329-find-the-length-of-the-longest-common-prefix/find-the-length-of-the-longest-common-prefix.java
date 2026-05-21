class Solution {
    public int longestCommonPrefix(int[] arr1, int[] arr2) {

        Set<String> prefSet = new HashSet<>();

        // store all prefixes from arr1
        for (int elem : arr1) {

            String s = String.valueOf(elem);

            String pref = "";

            for (char ch : s.toCharArray()) {
                pref += ch;
                prefSet.add(pref);
            }
        }

        int maxLen = 0;

        // check prefixes of arr2
        for (int elem : arr2) {

            String s = String.valueOf(elem);

            String pref = "";

            for (char ch : s.toCharArray()) {

                pref += ch;

                if (prefSet.contains(pref)) {
                    maxLen = Math.max(maxLen, pref.length());
                }
            }
        }

        return maxLen;
    }
}
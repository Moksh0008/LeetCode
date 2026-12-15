class Solution {
    public String longestCommonPrefix(String[] strs) {
        String str = strs[0];
        int count = 0;

        for(int i = 1; i < strs.length; i++) {
            count = 0;

            for(int j = 0; j < str.length() && j < strs[i].length(); j++) {
                if(strs[i].charAt(j) == str.charAt(j)) {
                    count++;
                }
                else {
                    break;
                }
            }

            str = str.substring(0, count);
        }

        return str;
    }
}
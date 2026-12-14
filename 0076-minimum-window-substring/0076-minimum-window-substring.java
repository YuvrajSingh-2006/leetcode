class Solution {
    public String minWindow(String s, String t) {
        if(s.length() < t.length()){
            return "";
        }
        int[] count = new int[128];
        for(char c : t.toCharArray()){
            count[c]++;
        }

        int left = 0;
        int start = 0;
        int minlength = Integer.MAX_VALUE;
        int required = t.length();

        for(int right = 0; right <s.length(); right++){
            char c =s.charAt(right);
            if(count[c] > 0){
                required--;
            }

            count[c]--;

            while(required == 0){
                if(right - left + 1 < minlength){
                    minlength = right - left + 1;
                    start = left;
                }

                char leftchar = s.charAt(left);
                count[leftchar]++;

                if(count[leftchar]>0){
                    required++;
                }
                left++;
            }
        }
        return minlength == Integer.MAX_VALUE ?"" : s.substring(start, start + minlength);
    }
}
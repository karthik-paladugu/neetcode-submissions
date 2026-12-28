class Solution {
    public boolean isPalindrome(String s) {
        int r = s.length() - 1;
        int l = 0;

        while (l < r) {
            if(l < r && !isAlphaNum(s.charAt(l))) {
                l++;
            } if(!isAlphaNum(s.charAt(r))){
                r--;
            }
            if(r > l && Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) {
                return false;
            }
            l++;r--;
        }
        return true;
    }

    public boolean isAlphaNum(char c) {
        return (c >= 'A' && c <= 'Z'
        || c >= 'a' && c <= 'z'
        || c >= '0' && c <= '9'
        );
    }
}

class Solution {
    public boolean validPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while(l < r){
            if(Character.isLetterOrDigit(s.charAt(l)) && Character.isLetterOrDigit(s.charAt(r)) && Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))){
                return isPalindrome(l, r - 1, s) || isPalindrome(l + 1, r, s);
            }

            l++;
            r--;
        }

        return true;
    }

    private boolean isPalindrome(int l, int r, String s){
        while(l < r){
            if(Character.isLetterOrDigit(s.charAt(l)) && Character.isLetterOrDigit(s.charAt(r)) && Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))){
                return false;
            }

            l++;
            r--;
        }

        return true;
    }
}
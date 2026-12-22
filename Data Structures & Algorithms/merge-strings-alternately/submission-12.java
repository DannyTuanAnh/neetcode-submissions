class Solution {
    public String mergeAlternately(String word1, String word2) {
        int i = 0;
        StringBuilder result = new StringBuilder();
        while(i < word1.length() && i < word2.length()){
            result.append(word1.charAt(i));
            result.append(word2.charAt(i));
            i++;
        }
        result.append(word2.substring(i));
        result.append(word1.substring(i));
        
        return result.toString();
    }


}
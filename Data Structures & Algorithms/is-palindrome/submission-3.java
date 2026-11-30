class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int st =0, end = n-1;
        while(st <end){
            char c1 = s.charAt(st);
            char c2 = s.charAt(end);
            c1 = Character.toLowerCase(c1);
            c2 = Character.toLowerCase(c2);
            if((Character.isAlphabetic(c1) || Character.isDigit(c1) )&& (Character.isAlphabetic(c2) || Character.isDigit(c2) )){
                if(c1 != c2)return false;
                st++;
                end--;
            }

            if(!(Character.isAlphabetic(c1) || Character.isDigit(c1) ))st++;
            if(!( Character.isAlphabetic(c2)|| Character.isDigit(c2)))end--;
        }
        return true;
    }
}

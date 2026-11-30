class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int st =0, end = n-1;
        while(st <end){
            char c1 = s.charAt(st);
            char c2 = s.charAt(end);
            c1 = Character.toLowerCase(c1);
            c2 = Character.toLowerCase(c2);
            if(((c1 >= 'a' && c1 <= 'z') || (c1 >= '0' && c1 <= '9')) &&(( c2 >= 'a' && c2 <= 'z')||(c2 >= '0' && c2 <= '9'))){
                if(c1 != c2)return false;
                st++;
                end--;
            }

            if((c1 < 'a' || c1 > 'z') && ( c1 > '9' || c1 < '0'))st++;
            if((c2 < 'a' || c2 > 'z') && (c2 >'9' || c2 <'0'))end--;
        }
        return true;
    }
}

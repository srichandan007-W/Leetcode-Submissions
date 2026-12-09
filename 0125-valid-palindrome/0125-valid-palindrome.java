class Solution {
    public boolean isPalindrome(String s) {
        String s_new = "";
        int n = s.length() ;
        for(int i =0; i< n; i++){
            char c = s.charAt(i);
            if(Character.isLetter(c)){
                s_new += Character.toLowerCase(c);
            }else if(Character.isDigit(c)){
                s_new += c;
            }
        }
        String reverse = new StringBuilder(s_new).reverse().toString();
        return s_new.equals(reverse);
    }
}
class Solution {
    public boolean isPalindrome(String s) {

        int i = 0 ; 
        int j = s.length() - 1;

        while(i < j){

        char s1 = s.charAt(i);
        char s2 = s.charAt(j);
        
        if(!Character.isLetterOrDigit(s1)){
            i = i + 1;
            continue;
        }
        if(!Character.isLetterOrDigit(s2)){
            j = j - 1;
            continue;
        }
        if(Character.toLowerCase(s1) != Character.toLowerCase(s2)){
            return false;
        }
        i = i + 1;
        j = j - 1;

        }

        return true;
    }
}

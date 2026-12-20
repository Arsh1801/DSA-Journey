class Solution {
    public boolean isPalindrome(int x) {
        if(x<0) return false;
        int rev = 0;
        int comp = x;
        while(comp>0){
            rev = (rev*10)+ (comp%10);
            comp = comp/10;
        }
        if (rev == x) return true;
        return false;
    }
}
class Solution {
    public boolean isPalindrome(int num) {
        int d;
        int r = 0;
        int n = num;
        while(n!=0) {
            d = n%10;
            n=n/10;
            r = r*10+d;
        }
        
        if (r == num) {
            return true;
        } else {
            return false;
        }
    }
}
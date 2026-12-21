import java.util.*;

class Solution {

    public int digits(int n) {
        int c = 0;
        while (n!=0) {
            n=n/10;
            c++;
        }
        return c;
    }
    public boolean isArmstrong(int num) {
        int d;
        int sum = 0;
        int n = num;
        int c = digits(num);
        
        while(n!=0) {
            d = n%10;
            sum += Math.pow(d,c);
            n=n/10;
        }

        if (sum == num) {
            return true;
        } else {
            return false;
        }
    }
}
import java.util.*;

class Solution {
    public int LCM(int n1, int n2) {

        int max = Math.max(n1,n2);
        int min = Math.min(n1,n2);

        int multiple = max;
        while(multiple%min != 0) {
            multiple += max;
        }

        return multiple;
    }
}
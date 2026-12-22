class Solution {
    public int LCM(int n1, int n2) {
        int multiple = n2;
        while(multiple%n1 != 0) {
            multiple += n2;
        }

        return multiple;
    }
}
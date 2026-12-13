class Solution {
    public int smallestEvenMultiple(int n) {
        int y;
        if(n%2!=0){
            y=n*2;
            return y;
        }
        else{
            y=n;
            return y;
        }
    }
}
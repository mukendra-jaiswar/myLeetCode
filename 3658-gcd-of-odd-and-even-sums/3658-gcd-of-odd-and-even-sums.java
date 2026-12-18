class Solution {
    public int gcdcalculate(int a,int b){
        if(b==0)
        {
            return a;
        }
        return gcdcalculate(b,a%b);
    }
    public int gcdOfOddEvenSums(int n) {
      return gcdcalculate((n*n),(n*n+n));
    }
}
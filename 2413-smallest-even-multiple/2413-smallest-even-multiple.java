class Solution {
    
    public int smallestEvenMultiple(int n) {
        int ans=n;
       if(n%2!=0){
        ans= n*2;
         return  ans;
       }
       return ans;
    }
}
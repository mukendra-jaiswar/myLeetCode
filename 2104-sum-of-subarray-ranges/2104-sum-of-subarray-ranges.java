class Solution {
    public long subArrayRanges(int[] nums) {
        List<Long>list=new ArrayList<>();
        long sum=0;
        for(int i=0;i<nums.length;i++)
        {
            long min=nums[i];
            long max=nums[i];
          for(int j=i+1;j<=nums.length-1;j++)
          {
            if(nums[j]>max){
                max=nums[j];
            }
            if(nums[j]<min)
            {
                min=nums[j];
            }
            list.add(max-min);
          }
          
        }
        
        for(long num1:list){
            sum+=num1;
        }
        return sum;

    }
}
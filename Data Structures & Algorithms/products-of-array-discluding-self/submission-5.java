class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] result=new int[n];
        
        int left=1;
        for(int i=0;i<n;i++)
        {
            result[i]=left;
            left*=nums[i];
        }

        int right=1;
        for(int j=n-1;j>=0;j--)
        {
            result[j]*=right;
            right*=nums[j];
        }
    
        return result;
    }
}  

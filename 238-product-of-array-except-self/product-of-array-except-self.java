class Solution {
    public int[] productExceptSelf(int[] nums) {
        int [] prod = new int[nums.length];
        prod[0]=1;
        for(int i=1;i<nums.length;i++){
            prod[i]=prod[i-1]*nums[i-1];
         }
          int suffix = 1;
          for(int i=prod.length-1; i>=0;i--){
            prod[i] *= suffix;
            suffix *= nums[i];
          }
          return prod;
        }
        
    }

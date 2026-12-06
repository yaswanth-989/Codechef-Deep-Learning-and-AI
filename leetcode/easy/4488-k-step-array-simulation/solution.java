class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int l = nums.length;
        for(int i = 0;i<k;i++){
            int up[]= new int[l];
            for(int j =0; j<l;j++){
                up[j]=nums[j];
                if(j>0 && nums[j] > nums[j-1]){
                    up[j]++;
                }
                if(j<l-1 && nums[j] <= nums[j+1]){
                    up[j]--;
                }
                    
            }
            nums = up;
        
            
        }
        
        return nums;
        
    }
}
class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[]newnums=new int[2];
        for (int i=0;i<nums.length;i++){
            for (int j=i;j<nums.length;j++){
                if(nums[i]+nums[j]==target && i !=j){
                    newnums[0]=i;
                    newnums[1]=j;
                    break;

                }
            }
        }
        return newnums;
    }
}

class Solution {
    public int pivotIndex(int[] nums) {
        int total=0;
        int leftSum=0,rightSum=0;
        for (int i=0;i<nums.length;i++){
            total+=nums[i];
        }
        for (int i=0;i<nums.length;i++){
            rightSum=total-leftSum-nums[i];
            if (rightSum==leftSum){
                return i;
            }
            else{
                leftSum+=nums[i];
            }
        }
        return -1;
    }
}
class Solution {
    public int pivotIndex(int[] nums) {
        for (int i=0;i<nums.length;i++){
            int sumLeft=0,sumRight=0;
            for (int j=nums.length-1;j>i;j--){
                sumRight+=nums[j];
            }
            for (int k=0;k<i;k++){
                sumLeft+=nums[k];
            }
            if (sumLeft==sumRight){
                return i;
            }
        }
        return -1;
    }
}
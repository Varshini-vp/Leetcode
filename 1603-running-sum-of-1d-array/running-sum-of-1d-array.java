class Solution {
    public int[] runningSum(int[] nums) {
        int[] arr=new int[nums.length];
        int sum=0;
        int i=0;
        for (int num:nums){
            sum+=num;
            arr[i]=sum;
            i++;
        }
        return arr;
    }
}
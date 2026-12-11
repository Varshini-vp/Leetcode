class Solution {
    public int missingNumber(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for (int num:nums){
            set.add(num);
        }
        int n=set.size();
        for (int i=1;i<=n;i++){
            if (!set.contains(i)){
                return i;
            }
        }
        return 0;
    }
}
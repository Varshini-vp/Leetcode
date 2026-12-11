class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        HashSet<Integer> set1=new HashSet<>();
        int n=nums.length;
        for (int num:nums){
            set.add(num);
        }
        for (int i=1;i<=n;i++){
            if (!set.contains(i))
            set1.add(i);
        }
        List<Integer> ans=new ArrayList<>(set1);
        return ans;
    }
}
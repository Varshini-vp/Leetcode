class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> map1=new HashMap<>();
        ArrayList<Integer> lst=new ArrayList<>();
        for (int num:nums1){
            map1.put(num,map1.getOrDefault(num,0)+1);
        }
        for (int num:nums2){
            if (map1.containsKey(num) && map1.get(num)!=0){
                lst.add(num);
                map1.put(num,map1.get(num)-1);
            }
        }
        int[] ans = lst.stream().mapToInt(Integer::intValue).toArray();
        return ans;
    }
}
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> map=new HashMap<>();
        HashSet<Integer> set=new HashSet<>();
        for (int num:nums1){
            map.put(num,map.getOrDefault(num,0)+1);
        }   
        for (int num:nums2){
            if (map.containsKey(num)&&map.get(num)!=0){
                set.add(num);
            }
        }
        return set.stream().mapToInt(Integer::intValue).toArray();
    }
}
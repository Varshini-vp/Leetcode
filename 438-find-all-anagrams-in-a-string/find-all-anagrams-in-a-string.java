class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();

        int n = s.length();
        int m = p.length();

        char[] pArray = p.toCharArray();
        Arrays.sort(pArray);
        String sortedP = new String(pArray);

        for (int i = 0; i <= n - m; i++) {
            String sub = s.substring(i, i + m);

            char[] subArray = sub.toCharArray();
            Arrays.sort(subArray);
            String sortedSub = new String(subArray);

            if (sortedSub.equals(sortedP)) {
                result.add(i);
            }
        }

        return result;
    }
}

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int j=0;
        int[] arr=new int[m+n];       
        for (int i=0;i<m;i++){
            arr[i]=nums1[i];
            j++;
        }
        for (int i=0;i<n;i++){
            arr[m+i]=nums2[i];
        }
        Arrays.sort(arr);
        for (int i=0;i<m+n;i++){
            nums1[i]=arr[i];
        }
        
    }
}
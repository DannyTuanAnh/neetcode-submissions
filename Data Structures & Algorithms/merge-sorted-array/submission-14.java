class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        for(int i = 0; i < n; i++){

            int l = m + i;
            nums1[l] = nums2[i];

            while(l > 0 && nums1[l-1] > nums1[l]){
                int temp = nums1[l];
                nums1[l] = nums1[l - 1];
                nums1[l - 1] = temp;
                l--;
            }
        }
    }
}
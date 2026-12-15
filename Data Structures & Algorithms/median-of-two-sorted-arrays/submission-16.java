class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int j = 0;
        int i = 0;
        int count = 0;

        int prev = 0;
        int curr = 0;

        int mid = (nums1.length + nums2.length) / 2;

        while (count <= mid) {
            prev = curr;

            if (i < nums1.length &&
                (j >= nums2.length || nums1[i] < nums2[j])) {
                curr = nums1[i++];
            } else {
                curr = nums2[j++];
            }

            count++;
        }

        if ((nums1.length + nums2.length) % 2 == 0) {
            return (prev + curr) / 2.0;
        }

        return curr;
    }
}
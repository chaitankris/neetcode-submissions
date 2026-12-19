class Solution {
    // https://www.youtube.com/watch?v=eUvfNcHhi5o 
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] small = nums1.length > nums2.length ? nums2 : nums1;
        int[] large = nums1.length > nums2.length ? nums1 : nums2;

        int totalLength = nums1.length + nums2.length;
        int l = 0;
        int h = small.length;

        while(l <= h){
            int partitionx = (l + h)/2 ;
            int partitiony = (totalLength +1)/2 - partitionx ;

            int l1  = partitionx == 0 ? Integer.MIN_VALUE : small[partitionx -1];
            int r1 = partitionx == small.length ? Integer.MAX_VALUE : small[partitionx];

            int l2  = partitiony == 0 ? Integer.MIN_VALUE : large[partitiony -1];
            int r2 = partitiony == large.length ? Integer.MAX_VALUE : large[partitiony];

            if(l1<=r2 && l2<=r1){
                double ans;
                // this is a valid partition;
                if(totalLength % 2 == 0){
                    ans = (double) ( Math.max(l1,l2) + Math.min(r1,r2) )/2;
                }else{
                   ans = (double) Math.max(l1,l2);
                }

                return ans;
            }else if(l1 >r2){
                h = partitionx -1;
            }else{
                l = partitionx + 1;
            }
        }

        return 0;
    }
}

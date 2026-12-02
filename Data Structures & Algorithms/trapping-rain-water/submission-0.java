class Solution {
    public int trap(int[] height) {
        if (height == null || height.length == 0)
            return 0;
        int n = height.length;
        // captur the left highest height index
        int[] l = new int[n];
        int lmax = height[0], rmax = height[n - 1];
        // captur the right highest height index
        int[] r = new int[n];

        l[0] = 0;
        r[n - 1] = n - 1;
        // populate left max heights index
        for (int i = 1; i < n; i++) {
            if (height[i] > lmax) {
                l[i] = i;
                lmax = height[i];
            } else {
                l[i] = l[i - 1];
            }
        }
        // populate right max heights index
        for (int i = n - 2; i >= 0; i--) {
            if (height[i] > rmax) {
                r[i] = i;
                rmax = height[i];
            } else {
                r[i] = r[i + 1];
            }
        }

        int area = 0;
        for (int i = 0; i < n; i++) {
            area += Math.min(height[r[i]], height[l[i]]) - height[i];
        }

        return area;
    }
}

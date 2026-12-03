class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        int i = 0;
        // we are going to store the indices in the stack.
        while (i < heights.length) {
            if (stack.isEmpty() || heights[i] >= heights[stack.peek()]) {
                stack.push(i);
                i += 1;
            } else {
                int top = stack.pop();
                // since the next element is shorter, we'll get the right pointor.
                int right = i - 1;
                // left pointer will be the next top on the stack.
                int left = stack.isEmpty() ? -1 : stack.peek();

                int area = heights[top] * (right - left);
                maxArea = Math.max(area, maxArea);
            }
        }

        while (!stack.isEmpty()) {
            int top = stack.pop();
            int width = stack.isEmpty() ? i : i - stack.peek() - 1;
            int area = heights[top] * width;
            maxArea = Math.max(area, maxArea);
        }

        return maxArea;
    }
}

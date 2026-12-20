class MedianFinder {
    PriorityQueue<Integer> upper;
    PriorityQueue<Integer> lower;

    public MedianFinder() {
        // Max-heap for the lower half of numbers
        lower = new PriorityQueue<>(Collections.reverseOrder());
        // Min-heap for the upper half of numbers
        upper = new PriorityQueue<>();
    }

    public void addNum(int num) {
        lower.offer(num);
        upper.offer(lower.poll());

        if (lower.size() < upper.size()) {
            lower.offer(upper.poll());
        }
    }

    public double findMedian() {
        if (lower.size() == upper.size()) {
            return lower.peek() + (upper.peek() - lower.peek()) / 2.0;
        }
        return lower.peek();
    }
}

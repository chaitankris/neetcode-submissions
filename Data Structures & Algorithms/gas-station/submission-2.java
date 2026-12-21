class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int tg = 0, tc = 0;
        for (int i = 0; i < gas.length; i++) {
            tg += gas[i];
            tc += cost[i];
        }

        if (tg < tc) {
            return -1;
        }

        int start = 0;
        int cc = 0;
        for (int i = 0; i < gas.length; i++) {
            cc += gas[i] - cost[i];
            // Only reset if the tank goes strictly negative
            if (cc < 0) {
                start = (i + 1) % gas.length;
                cc = 0; // Start fresh with an empty tank at the next station
            }
        }

        return start;
    }
}

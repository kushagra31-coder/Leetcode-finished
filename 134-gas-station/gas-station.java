// 134. Gas Station (Medium)
// Pattern: greedy — if the total gas is less than the total cost, no start
// works. Otherwise scan once keeping the tank balance from the current
// candidate start; whenever the balance goes negative, no station up to here
// can be the start, so restart the candidate at the next station.
// Time: O(n), Space: O(1)
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total = 0;
        int tank = 0;
        int start = 0;
        for (int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];
            total += diff;
            tank += diff;
            if (tank < 0) {
                start = i + 1;
                tank = 0;
            }
        }
        return total >= 0 ? start : -1;
    }
}

class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int count = 0;
        int n = gas.length;
        int totalSum = 0;
        int res =0;
        for(int i=0;i<n;i++){
            res += gas[i]-cost[i];
            if(res < 0){
                totalSum += res;
                res=0;
                count = i+1;
            }
        }
        totalSum += res;

        return totalSum >= 0 ? count : -1;
    }
}


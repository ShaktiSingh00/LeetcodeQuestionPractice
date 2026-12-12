// class Solution {
//     public long maxProduct(int[] nums) {
//         int n = nums.length;
//         Integer[] arr = new Integer[n];
//         for (int i = 0; i < n; i++) {
//             arr[i] = nums[i];
//         }

//         Arrays.sort(arr, (a, b) -> Integer.compare(Math.abs(a), Math.abs(b)));

//         long res = (long) arr[n - 1] * arr[n - 2];

//         if (res < 0) {
//             res = res * (-100000L);
//         } else {
//             res *= 100000L;
//         }
//         return res;
//     }
// }

class Solution {

    public long maxProduct(int[] nums) {
        long mx = 0;
        long mx2 = 0;
        for (int x : nums) {
            long v = Math.abs((long) x);
            if (v > mx) {
                mx2 = mx;
                mx = v;
            } else if (v > mx2) {
                mx2 = v;
            }
        }
        return mx * mx2 * 100000L;
    }
}
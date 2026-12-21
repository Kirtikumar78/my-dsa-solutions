class Solution {
    public int minSubarray(int[] nums, int p) {
        long totalSum = 0;

        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        int target = (int)(totalSum % p);

        if (target == 0) {
            return 0;
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        long prefixSum = 0;
        int minLength = nums.length;

        for (int i = 0; i < nums.length; i++) {

            prefixSum += nums[i];

            int remainder = (int)(prefixSum % p);

            int required = (remainder - target + p) % p;

            if (map.containsKey(required)) {

                int j = map.get(required);

                int length = i - j;

                minLength = Math.min(minLength, length);
            }

            // Store the latest index
            map.put(remainder, i);
        }

        if (minLength == nums.length) {
            return -1;
        }

        return minLength;
    }
}
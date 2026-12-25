/*
 * Sliding Window Maximum
 * Difficulty: Hard
 *
 * You are given an array of integers nums, there is a sliding window of size k which is moving from the very left of the array to the very right. You can only see the k numbers in the window. Each time the sliding window moves right by one position.

Return the max sliding window.

 
Example 1:

Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
Output: [3,3,5,5,6,7]
Explanation: 
Window position                Max
---------------               -----
[1  3  -1] -3  5  3  6  7       3
 1 [3  -1  -3] 5  3  6  7       3
 1  3 [-1  -3  5] 3  6  7       5
 1  3  -1 [-3  5  3] 6  7       5
 1  3  -1  -3 [5  3  6] 7       6
 1  3  -1  -3  5 [3  6  7]      7


Example 2:

Input: nums = [1], k = 1
Output: [1]


 
Constraints:


	1 <= nums.length <= 105
	-104 <= nums[i] <= 104
	1 <= k <= nums.length


 */

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> q = new ArrayDeque<>();
        int n = nums.length;
        int ans[] = new int[n - k + 1];
        int ansIndex = 0;

        for (int i = 0; i < k; i++) {
            while (!q.isEmpty() && q.peekFirst() <= i - k) {
                q.pollFirst();
            }
            // remove smaller elements from the rear
            while (!q.isEmpty() && nums[q.peekLast()] < nums[i]) {
                q.pollLast();

            }
            q.offerLast(i);

        }
        ans[ansIndex] = nums[q.peekFirst()];
        ansIndex++;
        for (int i = k; i < n; i++) {
            while (!q.isEmpty() && q.peekFirst() <= i - k) {
                q.pollFirst();
            }
            // remove smaller elements from the rear
            while (!q.isEmpty() && nums[q.peekLast()] < nums[i]) {
                q.pollLast();

            }
            q.offerLast(i);

            ans[ansIndex] = nums[q.peekFirst()];
            ansIndex++;
        }

        return ans;
    }
}
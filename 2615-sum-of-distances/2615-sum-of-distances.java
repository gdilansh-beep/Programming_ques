import java.util.*;

class Solution {
    public long[] distance(int[] nums) {
        int n = nums.length;
        long[] ans = new long[n];

        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.putIfAbsent(nums[i], new ArrayList<>());
            map.get(nums[i]).add(i);
        }

        for (List<Integer> list : map.values()) {
            long sum = 0;

            for (int i : list) {
                sum += i;
            }

            long left = 0;
            int size = list.size();

            for (int i = 0; i < size; i++) {
                long index = list.get(i);

                long right = sum - left - index;

                ans[(int) index] = index * i - left
                        + right - index * (size - i - 1);

                left += index;
            }
        }

        return ans;
    }
}
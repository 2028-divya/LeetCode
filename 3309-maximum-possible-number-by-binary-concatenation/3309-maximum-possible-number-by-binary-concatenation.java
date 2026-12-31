import java.util.*;

class Solution {
    public int maxGoodNumber(int[] nums) {
        Integer[] arr = {nums[0], nums[1], nums[2]};

        Arrays.sort(arr, (a, b) -> {
            String x = Integer.toBinaryString(a);
            String y = Integer.toBinaryString(b);

            return (y + x).compareTo(x + y);
        });

        StringBuilder sb = new StringBuilder();

        for (int num : arr) {
            sb.append(Integer.toBinaryString(num));
        }

        return Integer.parseInt(sb.toString(), 2);
    }
}
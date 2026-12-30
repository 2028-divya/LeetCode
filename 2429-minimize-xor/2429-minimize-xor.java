class Solution {
    public int minimizeXor(int num1, int num2) {
        int bits = Integer.bitCount(num2);
        int ans = 0;

        // First, keep the set bits of num1
        for (int i = 30; i >= 0 && bits > 0; i--) {
            if ((num1 & (1 << i)) != 0) {
                ans |= (1 << i);
                bits--;
            }
        }

        // Add remaining set bits at lowest positions
        for (int i = 0; i <= 30 && bits > 0; i++) {
            if ((num1 & (1 << i)) == 0) {
                ans |= (1 << i);
                bits--;
            }
        }

        return ans;
    }
}
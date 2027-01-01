class Solution {
    public int maximumXorProduct(long a, long b, int n) {
        long x = 0;

        for (int i = n - 1; i >= 0; i--) {
            long bit = 1L << i;

            boolean bitA = (a & bit) != 0;
            boolean bitB = (b & bit) != 0;

            if (bitA == bitB) {
                if (!bitA) {
                    x |= bit;
                }
            } else {
                long mask = ~((bit << 1) - 1);

                long prefixA = (a ^ x) & mask;
                long prefixB = (b ^ x) & mask;

                if (prefixA <= prefixB) {
                    if (!bitA) x |= bit;
                } else {
                    if (!bitB) x |= bit;
                }
            }
        }

        long ansA = a ^ x;
        long ansB = b ^ x;
        long mod = 1_000_000_007L;

        return (int) ((ansA % mod) * (ansB % mod) % mod);
    }
}
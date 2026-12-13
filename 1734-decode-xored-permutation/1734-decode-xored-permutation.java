class Solution {
    public int[] decode(int[] encoded) {
        int n = encoded.length + 1;
        int[] perm = new int[n];

        int total = 0;

        for (int i = 1; i <= n; i++) {
            total ^= i;
        }

        int xor = 0;

        for (int i = 1; i < n - 1; i += 2) {
            xor ^= encoded[i];
        }

        perm[0] = total ^ xor;

        for (int i = 0; i < encoded.length; i++) {
            perm[i + 1] = perm[i] ^ encoded[i];
        }

        return perm;
    }
}
public class L190 {
    /**
     * 190. Reverse Bits
     * Reverse bits of a given 32 bits signed integer.
     *
     *
     *
     * Example 1:
     *
     * Input: n = 43261596
     *
     * Output: 964176192
     *
     * Explanation:
     *
     * Integer	Binary
     * 43261596	00000010100101000001111010011100
     * 964176192	00111001011110000010100101000000
     * Example 2:
     *
     * Input: n = 2147483644
     *
     * Output: 1073741822
     *
     * Explanation:
     *
     * Integer	Binary
     * 2147483644	01111111111111111111111111111100
     * 1073741822	00111111111111111111111111111110
     *
     *
     * Constraints:
     *
     * 0 <= n <= 231 - 2
     * n is even.
     *
     *
     * Follow up: If this function is called many times, how would you optimize it?
     * */

    public int reverseBits0(int n) {
        return Integer.reverse(n);
    }

    class Solution {
        private static final int m0 = 0x55555555; // 01010101 ...
        private static final int m1 = 0x33333333; // 00110011 ...
        private static final int m2 = 0x0f0f0f0f; // 00001111 ...
        private static final int m3 = 0x00ff00ff; // 00000000111111110000000011111111

        public int reverseBits(int n) {
            n = n>>>1&m0 | (n&m0)<<1; // 交换相邻位
            n = n>>>2&m1 | (n&m1)<<2; // 两个两个交换
            n = n>>>4&m2 | (n&m2)<<4; // 四个四个交换
            n = n>>>8&m3 | (n&m3)<<8; // 八个八个交换
            return n>>>16 | n<<16;    // 交换高低 16 位
        }
    }
}

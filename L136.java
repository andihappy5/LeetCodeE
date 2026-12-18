public class L136 {
    static void main() {
        System.out.println(2^2^3);
    }

    public int singleNumber(int[] nums) {
        int tmp = nums[0];
        for (int i = 1; i < nums.length ; i++) {
            tmp ^= nums[i];
        }
        return tmp;
    }
}

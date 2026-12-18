public class L125 {
    /**
     * 125. Valid Palindrome
     * A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.
     * <p>
     * Given a string s, return true if it is a palindrome, or false otherwise.
     * <p>
     * <p>
     * <p>
     * Example 1:
     * <p>
     * Input: s = "A man, a plan, a canal: Panama"
     * Output: true
     * Explanation: "amanaplanacanalpanama" is a palindrome.
     * Example 2:
     * <p>
     * Input: s = "race a car"
     * Output: false
     * Explanation: "raceacar" is not a palindrome.
     * Example 3:
     * <p>
     * Input: s = " "
     * Output: true
     * Explanation: s is an empty string "" after removing non-alphanumeric characters.
     * Since an empty string reads the same forward and backward, it is a palindrome.
     * <p>
     * <p>
     * Constraints:
     * <p>
     * 1 <= s.length <= 2 * 105
     * s consists only of printable ASCII characters.
     *
     */

    static void main() {
        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println(isPalindrome("race a car"));
        System.out.println(isPalindrome("."));
        System.out.println(isPalindrome("0p"));
    }

    public static boolean isPalindrome(String s) {
        if (s.isEmpty() || s.isBlank()) return true;
        int i = 0;
        int j = s.length() - 1;
        while (i <= j) {
            if(Character.isLetterOrDigit(s.charAt(i))){
                if(Character.isLetterOrDigit(s.charAt(j))){
                    if (Character.toLowerCase(s.charAt(i)) == Character.toLowerCase(s.charAt(j))) {
                        i++;
                        j--;
                    }else{
                        return false;
                    }
                }else{
                    j--;
                }
            }else{
                i++;
            }
        }
        return true;
    }
}

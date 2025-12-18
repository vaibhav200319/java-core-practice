// Program to check palindrome number
public class PalindromeNumber {

    public static boolean isPalindrome(int num) {
        int original = num, reverse = 0;

        while (num != 0) {
            reverse = reverse * 10 + num % 10;
            num /= 10;
        }
        return original == reverse;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome(121)); // true
    }
}

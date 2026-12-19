/*class Solution {
    public boolean isPalindrome(int x) {
       // int rem = 0;
        if(x<0){
            return false;
        }
        int n=x;
        int rev = 0;
        while(n > 0){
                rev = rev*10+n%10;
                n=n/10;
            }
            
            return rev == x;
    }
}*/

class Solution {
    public boolean isPalindrome(int x) {

        if (x < 0) {
            return false;
        }

        int original = x;
        int reverse = 0;

        while (x > 0) {
            int digit = x % 10;

            reverse = reverse * 10 + digit;

            x = x / 10;
        }

        return original == reverse;
    }
}
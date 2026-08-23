//problem 7
class reverseInteger{
    public static void main(String[] args) {
        int x = 1000002;
        int rev = 0;
        while (x != 0) {
            int digit = x % 10;
            if (rev > Integer.MAX_VALUE / 10 || rev < Integer.MIN_VALUE / 10) {
                System.out.println("01");
                break;
            }

            rev = rev * 10 + digit;
            x = x / 10;
        }
        System.out.println(rev);
    }
}
class pallindrom{
    public static void main(String[] args) {
        String s="anana";
        System.out.println(isPalindrome(s));
    }

    
    public static boolean isPalindrome(String s) {
        s= s.toLowerCase().replaceAll("[^A-Za-z0-9]","");
        int st=0;
        int end=s.length()-1;
        while(st<=end){
            if(s.charAt(st)!=s.charAt(end)){
                return false;
            }
            st++;
            end--;
        }return true;
    }
}
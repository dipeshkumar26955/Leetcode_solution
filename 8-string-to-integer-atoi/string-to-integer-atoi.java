class Solution {
    public int myAtoi(String s) {
        // int num = 0;
        // int sign = 1;
        // for(int i=0;i<s.length();i++){
        //     if(Character.isWhitespace(s.charAt(i))){
        //         continue;
        //     }
        //     if (s.charAt(i) == '-') {
        //         sign = -1;
        //         continue;
        //     }

        //     if (s.charAt(i) == '+') {
        //         continue;
        //     }
        //     if(Character.isLetter(s.charAt(i))){
        //         return num;
        //     }
        //     if(!Character.isDigit(s.charAt(i))){
        //         return sign * num;
        //     }
        //     num = num*10+(s.charAt(i)- '0');
        // }
        // return sign * num;

        int i = 0;
        int n = s.length();
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }
        int sign = 1;
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            if (s.charAt(i) == '-') {
                sign = -1;
            }
            i++;
        }
        long num = 0;
        while (i < n && Character.isDigit(s.charAt(i))) {
            num = num * 10 + (s.charAt(i) - '0');
            if (sign * num > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (sign * num < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
            i++;
        }
        return (int) (sign * num);
    }
}
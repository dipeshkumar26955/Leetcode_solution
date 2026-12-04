class Solution {
    public int romanToInt(String s) {
        // int sum=0;
        // for(char ch : s.toCharArray()){
        //     if(ch == 'I'){
        //         sum+=1;
        //     }
        //     else if(ch == 'V'){
        //         sum+=5;
        //     }
        //     else if(ch == 'X'){
        //         sum+=10;
        //     }
        //     else if(ch =='L'){
        //         sum+=50;
        //     }
        //     else if(ch == 'C'){
        //         sum+=100;
        //     }
        //     else if(ch == 'D'){
        //         sum+=500;
        //     }
        //     else if(ch == 'M'){
        //         sum+=1000;
        //     }
        // }
        // return sum;

        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            int curr = value(s.charAt(i));
            if (i < s.length() - 1 && curr < value(s.charAt(i + 1))) {
                sum -= curr;
            } else {
                sum += curr;
            }
        }
        return sum;
    }
    int value(char ch) {
        if (ch == 'I') return 1;
        if (ch == 'V') return 5;
        if (ch == 'X') return 10;
        if (ch == 'L') return 50;
        if (ch == 'C') return 100;
        if (ch == 'D') return 500;
        return 1000; // M
    }
}
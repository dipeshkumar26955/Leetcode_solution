class Solution {
    public int fun(int n){
        int sum=0;
        int x;
        if(n<10){
            return n;
        }
        while(n!=0){
            x=n%10;
            sum=sum+x;
            n=n/10;
        }
        return fun(sum);
    }
    public int addDigits(int num) {
        int ans = fun(num);
        return ans;
    }
}
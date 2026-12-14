class Solution {
    public int ans(int n, int k){
        if(n == 1){
            return 0;
        }
        return (ans(n-1,k)+k)%n;
    }
    public int findTheWinner(int n, int k) {
        // ArrayList<Integer> num = new ArrayList<>();
        // int index = 0;
        // for(int i=1;i<=n;i++){
        //     num.add(i);
        // }
        // while(num.size() != 1){
        //     index = (index+k-1)%num.size();
        //     num.remove(index);
        // }
        // return num.get(0);

        int winner = ans(n,k)+1;
        return winner;
    }
}
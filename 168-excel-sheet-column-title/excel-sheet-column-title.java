class Solution {
    public char call(int n){
        return (char)('A' + n);
    }
    public String convertToTitle(int columnNumber) {
        StringBuilder ans = new StringBuilder();
        while(columnNumber != 0){
            int num = (columnNumber - 1)%26;
            ans.append(call(num));
            columnNumber = (columnNumber - 1)/26;   
        }
        return ans.reverse().toString();
    }
}
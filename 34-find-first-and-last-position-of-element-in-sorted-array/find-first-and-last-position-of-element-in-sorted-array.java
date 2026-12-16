class Solution {
    public int[] searchRange(int[] nums, int target) {
        int left =0;
        int right = nums.length-1;
        int mid;
        int ans=-1;
        while(left<=right){
            mid = left+(right-left)/2;
            if(nums[mid] == target) {
                ans = mid;
                right = mid - 1;
            }
            else if(nums[mid]<target){
                left = mid+1;
            }
            else{
                right = mid-1;
            }
        }
        int l = 0;
        int r = nums.length-1;
        int m;
        int ans1 = -1; 
        while(l<=r){
            mid = l+(r-l)/2;
            if(nums[mid] == target) {
                ans1 = mid;
                l = mid + 1;
            }
            else if(nums[mid]<target){
                l = mid+1;
            }
            else{
                r= mid-1;
            }
        }
        return new int[]{ans,ans1};
    }
}
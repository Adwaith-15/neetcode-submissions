class Solution {
    public int[] sortArrayByParity(int[] nums) {
        if(nums.length==1 || nums.length==0) return nums;
        int l=0,r=nums.length-1;
        while(l<r){
            if(nums[l]%2!=0 || nums[r]%2==0){
                int temp=nums[l];
                nums[l]=nums[r];
                nums[r]=temp;
                l++;
                r--;
            }
            if(nums[l]%2==0){

            }
        }
        return nums;
        

    }
}
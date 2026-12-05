class Solution {
    public int arithmeticTriplets(int[] nums, int diff) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i;j<nums.length;j++){
                for(int k=j;k<nums.length;k++){
                    int absji=nums[j]-nums[i];
                    int abskj=nums[k]-nums[j];
                    if(absji==diff && abskj==diff) count++;
                }
            }
        }
        return count;
    }
}
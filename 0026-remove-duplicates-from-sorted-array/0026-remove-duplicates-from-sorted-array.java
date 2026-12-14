class Solution {
    public int removeDuplicates(int[] nums) {
        int[] count = new int[100];
        int counts=0;
        int x=0;
        for(int i=0;i<nums.length;i++){
            x=0;
            for(int j=0;j<counts;j++){
                if(nums[i]==nums[j]){
                    x=1;
                    break;
                }
                
            }
            if(x==0){ 
                nums[counts]=nums[i];
                counts++; }
        } 
        return counts;
    }
}
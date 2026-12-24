class Solution {
    public int removeElement(int[] nums, int val) {
        ArrayList<Integer> List = new ArrayList<>();
    for(int i=0;i<nums.length;i++){
    List.add(nums[i]);
    }  

   for (int i = List.size() - 1; i >= 0; i--) {
    if (List.get(i) == val) {
        List.remove(i);
    }
}

for (int i = 0; i < List.size(); i++) {
    nums[i] = List.get(i);
}

    return List.size();
        
    }
}
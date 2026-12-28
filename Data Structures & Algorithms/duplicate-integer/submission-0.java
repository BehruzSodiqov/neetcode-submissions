class Solution {
    public boolean hasDuplicate(int[] nums) {
        var a=new HashSet<Integer>();
        for(int i=0; i<nums.length; i++){
            if(a.contains(nums[i]))
            return true;
           a.add(nums[i]);
        }
        return false;
    }
}
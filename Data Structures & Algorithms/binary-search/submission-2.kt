class Solution {
    fun search(nums: IntArray, target: Int): Int {
        var r = nums.size - 1
        var l = 0
        
        while ( l <= r ){
            val m: Int = l + (r-l) / 2

            if(nums[m] < target){
                l = m + 1
            } else if (nums[m] > target){
                r = m - 1
            }else {
                return m
            }
        }
        return -1
    }
}

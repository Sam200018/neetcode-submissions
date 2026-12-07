class Solution {
    fun search(nums: IntArray, target: Int): Int {
        var l = 0
        var r = nums.size - 1
        var minIndex = 0

        while (l < r) {
            val m = l + (r - l)/2

            if (nums[m] > nums[r]){
                l = m + 1
            } else {
                r = m
            }
        
        }

        if(target <= nums[nums.size-1] && target>= nums[l]) {
            r = nums.size -1 
        } else {
            r = l - 1
            l = 0
        }
        
        while (l <= r) {
            val m = l + (r - l)/2

            when {
                nums[m] == target -> return m
                nums[m] > target -> r = m - 1
                else -> l = m + 1
            }
        }

        return -1 
    }
}

// [] x not possible 
// not empty
// pos and neg numbers

// brute force sol: O(n^2)
// go trough the array and put a starting point 
// to sum from there and check the max vs max already saved
// return the max

// optimal sol: O(n)
// using sliding windown technic 
// if the sum is bigger than 0 increment the window
// if the sum is less than 0 and l <= r close the window  
// maxSum = 8
// sum = -2
// -2,1,-3,4,-1,2,1,-5,4
//  l
//   r

class Solution {
    fun maxSubArray(nums: IntArray): Int {
        var maxSum = Int.MIN_VALUE
        var l = 0 
        var sum = 0
        for (r in nums.indices){
            while (sum < 0 && l < r){
                sum -= nums[l]
                l++
            }
            sum += nums[r]
            maxSum = max(sum, maxSum)
        }
        return maxSum 
    }
}

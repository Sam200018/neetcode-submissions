/*
maxLen = 4
frec: {A:2, B:3}
len: r-l + 1 = 5
k = 1
maxF = 4
AAABABB
  l
      r
*/

class Solution {
    fun characterReplacement(s: String, k: Int): Int {
        val freqMap = mutableMapOf<Char, Int>()
        var maxLen = 0
        var l = 0 
        var maxFreq = 0 
        for (r in s.indices) {
            val rChar = s[r]
            freqMap[rChar] = freqMap.getOrDefault(rChar, 0) + 1
            maxFreq = max(maxFreq, freqMap[rChar]!!)
            while(r - l + 1 - maxFreq > k){
                val lChar = s[l]
                freqMap[lChar] = freqMap[lChar]!! - 1
                l++
            }
            maxLen = max(maxLen,r - l + 1)
        }
        return maxLen
    }
}

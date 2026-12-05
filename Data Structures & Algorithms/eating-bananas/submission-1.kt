class Solution {
    fun minEatingSpeed(piles: IntArray, h: Int): Int {
        fun isKWorks(k:Int): Boolean{
            var hours = 0
            for (p in piles){
                hours += ceil((p.toDouble()/k)).toInt()
            }
            return hours <= h
        }
        var l = 1
        var r = piles.max() + 1

        while (l < r){
            val k:Int = (r + l)/2

            when {
                isKWorks(k) -> r = k 
                !isKWorks(k) -> l = k + 1
            }
            
        }
        return l

    }
}

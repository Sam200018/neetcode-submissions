// I can't have this twice [alice, happy, 1] 
// i can have same timestamp but a different key

// create a map of list of pairs(timestamps, value)
// for set
// look for the key, and append a new value

// for get
// look for the key, if not exits return ""
// once i get the key, look for the timestamp asked for
// if got that timestamp, return value
// get the bigger timestamp but less than timestamp asked for

class TimeMap() {
    data class Times(val time:Int, val str: String)
    val store = hashMapOf<String, MutableList<Times>>()

    fun set(key: String, value: String, timestamp: Int) {
        store.getOrPut(key) {
            mutableListOf<Times>()
        }.add(Times(timestamp,value))
    }

    fun get(key: String, timestamp: Int): String {
        val entries = store.get(key)
        if (entries == null || entries[0].time>timestamp) return ""

        var l = 0
        var r = entries.size - 1
        var res = ""

        while (l <= r){
            val m = l + (r - l)/2

            when {
                entries[m].time == timestamp -> return entries[m].str
                entries[m].time < timestamp -> {
                    res = entries[m].str
                    l = m + 1
                }
                else -> r = m - 1
            }
        }
        return res
    }
}

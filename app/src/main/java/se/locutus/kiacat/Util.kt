package se.locutus.kiacat

import java.text.SimpleDateFormat
import java.util.*

class Util {
    companion object{

        fun FormattedTime() : String {
            val sdf = SimpleDateFormat("MM-dd HH:mm:ss")
            return sdf.format(Date())
        }
    }
}
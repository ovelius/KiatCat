package se.locutus.kiacat

import java.lang.StringBuilder
import java.text.SimpleDateFormat
import java.util.*

class Util {
    companion object{

        fun formattedTime() : String {
            val sdf = SimpleDateFormat("MM-dd HH:mm:ss")
            return sdf.format(Date())
        }

        fun formatStackTrace(trace : Array<StackTraceElement>) : String {
            val builder = StringBuilder()
            for (el in trace) {
                builder.append(el.toString())
                builder.append("\n")
            }
            return builder.toString()
        }
    }
}
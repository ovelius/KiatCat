package se.locutus.kiacat

import android.os.Environment
import java.io.File
import java.lang.Exception

class FileLogger {
    companion object {
        const val LOGFILE = "kia_cat_app_log.txt"
        fun logToFile(line : String) : Boolean{
            try {
                val current = readLog()
                File(
                    Environment.getExternalStorageDirectory(),
                    LOGFILE
                ).writeText("$current$line\n")
            } catch (e : Exception) {
                e.printStackTrace()
                return false
            }
            return true
        }

        fun removeLog() {
            File(
                Environment.getExternalStorageDirectory(),
                LOGFILE
            ).delete()
        }

        fun readLog() : String {
            return try {
                File(Environment.getExternalStorageDirectory(), LOGFILE).readText()
            } catch (e : Exception) {
                ""
            }
        }
    }
}
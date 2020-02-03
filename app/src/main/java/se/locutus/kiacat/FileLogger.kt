package se.locutus.kiacat

import android.os.Environment
import java.io.File
import java.lang.Exception

class FileLogger {
    companion object {
        val LOGFILE = "kia_cat_app_log.txt"
        fun LogToFile(line : String) : Boolean{
            try {
                val current = ReadLog()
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

        fun RemoveLog() {
            File(
                Environment.getExternalStorageDirectory(),
                LOGFILE
            ).delete()
        }

        fun ReadLog() : String {
            try {
                return File(Environment.getExternalStorageDirectory(), LOGFILE).readText()
            } catch (e : Exception) {
                return ""
            }
        }
    }
}
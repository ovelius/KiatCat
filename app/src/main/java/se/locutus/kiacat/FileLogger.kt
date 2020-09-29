package se.locutus.kiacat

import android.os.Environment
import se.locutus.kiacat.proto.Messages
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

        fun listDir(dir : String) : ArrayList<Messages.DirectoryItem> {
            val file = if (dir.startsWith("/")) File(dir) else File(Environment.getExternalStorageDirectory(), dir)
            val items = ArrayList<Messages.DirectoryItem>()
            for (f in file.listFiles()) {
                items.add(Messages.DirectoryItem.newBuilder()
                    .setName(f.name)
                    .setIsDirectory(f.isDirectory)
                    .setSize(f.length())
                    .build())
            }
            return items
        }

        fun readFileBinary(filename : String) : ByteArray {
            val file = if (filename.startsWith("/")) File(filename) else File(Environment.getExternalStorageDirectory(), filename)
            return file.readBytes()
        }

        fun readLog() : String {
            return readFile(LOGFILE)
        }

        fun readFile(filename : String) : String {
            return try {
                if (filename.startsWith("/")) {
                    File(filename).readText()
                } else {
                    File(Environment.getExternalStorageDirectory(), filename).readText()
                }
            } catch (e : Exception) {
                ""
            }
        }
    }
}
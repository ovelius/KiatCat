package se.locutus.kiacat

import android.content.Context
import java.lang.StringBuilder
import java.text.SimpleDateFormat
import java.util.*
import android.content.Intent
import android.content.Intent.*
import android.net.Uri
import android.os.Environment.getExternalStorageDirectory
import android.util.Log
import java.io.BufferedInputStream
import java.io.File
import java.io.FileOutputStream
import java.net.URL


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

        fun downloadAndInstallPackage(context : Context, url : String) {
            val file = downloadFile(url)
            if (file != null) {
                val fFile = File(file)
                val promptInstall = Intent(ACTION_VIEW)
                    .setDataAndType(
                        Uri.fromFile(fFile),
                        "application/vnd.android.package-archive"
                    )
                promptInstall.addFlags(FLAG_ACTIVITY_NEW_TASK)
                promptInstall.addFlags(FLAG_GRANT_READ_URI_PERMISSION)
                context.startActivity(promptInstall)
            }
        }

        private fun downloadFile(url:String):String? {
            val fileName = getExternalStorageDirectory().toString() + "/update.apk"
            try {
                val url = URL(url)
                val connection = url.openConnection()
                    connection.connect()
                File(fileName).delete()
                val input = BufferedInputStream(url.openStream(), 8192)
                val output = FileOutputStream(fileName)
                val data = ByteArray(2048)

                do {
                    val count = input.read(data)
                    if (count < 0) break
                    output.write(data, 0, count)
                } while (true)

                output.flush()
                output.close()
                input.close()

                }
            catch (e:Exception) {
              Log.e("Error: ", e.message)
                return null
            }
            return fileName
        }

    }
}
package com.arch.launcher

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import java.io.File

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val button = Button(this).apply {
            text = "Arch Linux"
            textSize = 18f
            setPadding(40, 40, 40, 40)
            setOnClickListener {
                val script = File(getExternalFilesDir(null), "go.sh")
                if (!script.exists()) {
                    assets.open("go.sh").use { input ->
                        script.outputStream().use { output -> input.copyTo(output) }
                    }
                    script.setExecutable(true)
                }

                val intent = Intent(Intent.ACTION_VIEW).apply {
                    data = Uri.parse("termux://")
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                try { startActivity(intent) } catch (_: Exception) {}

                Runtime.getRuntime().exec(arrayOf("/system/bin/sh", "-c", "am start --user 0 -n com.termux.x11/com.termux.x11.MainActivity"))
                Runtime.getRuntime().exec(arrayOf("/system/bin/sh", "-c", "sh ${script.absolutePath}"))
            }
        }

        setContentView(button)
    }
}

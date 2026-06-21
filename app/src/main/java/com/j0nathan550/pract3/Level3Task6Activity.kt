package com.j0nathan550.pract3

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Level3Task6Activity : AppCompatActivity() {

    private val PICK_FILES = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level3_task6)

        findViewById<Button>(R.id.btnPickFiles).setOnClickListener {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "*/*"
                putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true)
            }
            startActivityForResult(intent, PICK_FILES)
        }
    }

    @Deprecated("Using onActivityResult for SAF compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode != PICK_FILES || resultCode != Activity.RESULT_OK) return

        val uris = mutableListOf<Uri>()
        val clip = data?.clipData
        if (clip != null) {
            for (i in 0 until clip.itemCount) uris.add(clip.getItemAt(i).uri)
        } else {
            data?.data?.let { uris.add(it) }
        }

        val sb = StringBuilder()
        var total = 0
        for (uri in uris) {
            val name = uri.lastPathSegment ?: uri.toString()
            try {
                val text = contentResolver.openInputStream(uri)?.bufferedReader()?.readText() ?: ""
                val count = countSentences(text)
                sb.appendLine("$name: $count речень")
                total += count
            } catch (e: Exception) {
                sb.appendLine("$name: помилка читання")
            }
        }
        sb.append("\nЗагалом: $total речень у ${uris.size} файлах")
        findViewById<TextView>(R.id.tvResult).text = sb.toString()
    }

    private fun countSentences(text: String): Int {
        if (text.isBlank()) return 0
        val count = Regex("[.!?]+").findAll(text).count()
        return if (count == 0) 1 else count
    }
}

package com.j0nathan550.pract3

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Level4Task6Activity : AppCompatActivity() {

    private val PICK_FILES = 2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level4_task6)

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

        if (uris.size < 2) {
            findViewById<TextView>(R.id.tvResult).text = "Оберіть щонайменше 2 файли"
            return
        }

        val fileLines = uris.map { uri ->
            try {
                contentResolver.openInputStream(uri)?.bufferedReader()?.readLines()
                    ?.map { it.trim() }?.filter { it.isNotEmpty() } ?: emptyList()
            } catch (e: Exception) {
                emptyList()
            }
        }

        // Find lines that appear in more than one file
        val lineToFileIndices = mutableMapOf<String, MutableSet<Int>>()
        fileLines.forEachIndexed { fileIdx, lines ->
            lines.toSet().forEach { line ->
                lineToFileIndices.getOrPut(line) { mutableSetOf() }.add(fileIdx)
            }
        }
        val identical = lineToFileIndices.filter { it.value.size > 1 }

        val sb = StringBuilder()
        sb.appendLine("Файлів обрано: ${uris.size}")
        sb.appendLine("Однакових рядків: ${identical.size}")
        if (identical.isNotEmpty()) {
            sb.appendLine()
            sb.appendLine("Рядки, спільні для кількох файлів:")
            identical.forEach { (line, indices) ->
                sb.appendLine("  [${indices.size} файли] «$line»")
            }
        }
        findViewById<TextView>(R.id.tvResult).text = sb.toString()
    }
}

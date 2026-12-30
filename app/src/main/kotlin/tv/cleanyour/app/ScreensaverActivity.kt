
package tv.cleanyour.app

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class ScreensaverActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val info = TextView(this).apply {
            text = "Ketik alamat yang tampil di TV"
            textSize = 18f
        }
        val address = EditText(this).apply {
            hint = "192.168.1.101:8080/1234"
            setSingleLine()
        }
        val open = Button(this).apply {
            text = "Pilih video atau foto"
            setOnClickListener {
                val value = address.text.toString().trim()
                    .removePrefix("http://")
                if (value.isEmpty()) return@setOnClickListener
                runCatching {
                    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("http://$value")))
                }.onFailure {
                    Toast.makeText(context, "Browser tidak ditemukan", Toast.LENGTH_SHORT).show()
                }
            }
        }

        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 160, 48, 48)
            addView(info)
            addView(address)
            addView(open)
        })
    }
}

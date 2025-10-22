package dev.lkey.weather

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.yandex.div.core.view2.Div2View
import org.json.JSONObject

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val divView = findViewById<Div2View>(R.id.div_view)
        val divJson = """
        {
          "type": "container",
          "orientation": "vertical",
          "items": [
            {
              "type": "text",
              "text": "Привет, DivKit!",
              "font_size": 24,
              "font_weight": "bold"
            },
            {
              "type": "text",
              "text": "Это мой первый экран.",
              "font_size": 18
            }
          ]
        }
        """.trimIndent()

        val json = JSONObject(divJson)
        val divContext = Div2Context(this)
        divView.setData(json, divContext)
    }
}
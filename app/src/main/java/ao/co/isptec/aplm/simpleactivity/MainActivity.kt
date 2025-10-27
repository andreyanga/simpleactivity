package ao.co.isptec.aplm.simpleactivity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val startBtn = findViewById<Button>(R.id.btnStart)
        val stopBtn = findViewById<Button>(R.id.btnStop)

        val app = application as MyApp

        startBtn.setOnClickListener {
            // Incrementa o contador e inicia o serviço
            app.serviceCounter++
            val intent = Intent(this, MyService::class.java)
            startService(intent)
        }

        stopBtn.setOnClickListener {
            val intent = Intent(this, MyService::class.java)
            stopService(intent)
        }
    }
}

package com.dit.multihello

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.dit.multihello.R

class MainActivity : AppCompatActivity() {
    private val tag = "Lifecycle"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d(tag, "Main: onCreate")

        findViewById<Button>(R.id.btnNext).setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }
    }

    override fun onStart() { super.onStart(); Log.d(tag, "Main: onStart") }
    override fun onResume() { super.onResume(); Log.d(tag, "Main: onResume") }
    override fun onPause() { super.onPause(); Log.d(tag, "Main: onPause") }
    override fun onStop() { super.onStop(); Log.d(tag, "Main: onStop") }
    override fun onRestart() { super.onRestart(); Log.d(tag, "Main: onRestart") }
    override fun onDestroy() { super.onDestroy(); Log.d(tag, "Main: onDestroy") }
}
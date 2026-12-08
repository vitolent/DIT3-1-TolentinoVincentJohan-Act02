package com.dit.multihello

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    private val tag = "Lifecycle"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        Log.d(tag, "Second: onCreate")
    }

    override fun onStart() { super.onStart(); Log.d(tag, "Second: onStart") }
    override fun onResume() { super.onResume(); Log.d(tag, "Second: onResume") }
    override fun onPause() { super.onPause(); Log.d(tag, "Second: onPause") }
    override fun onStop() { super.onStop(); Log.d(tag, "Second: onStop") }
    override fun onRestart() { super.onRestart(); Log.d(tag, "Second: onRestart") }
    override fun onDestroy() { super.onDestroy(); Log.d(tag, "Second: onDestroy") }
}
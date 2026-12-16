package com.example.schoolbar
import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this)
        tv.text = Schedule.getDayName(Schedule.getDayIndex()) + "\n" + Schedule.currentInfo()
        tv.textSize = 20f
        tv.gravity = Gravity.CENTER
        setContentView(tv)
    }
}
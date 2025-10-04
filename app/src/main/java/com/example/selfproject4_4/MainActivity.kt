package com.example.selfproject4_4

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.system.exitProcess

class MainActivity : AppCompatActivity() {
    lateinit var Text1: TextView
    lateinit var switch1: Switch
    lateinit var Text2: TextView
    lateinit var Rgroup1: RadioGroup
    lateinit var rdoOreo: RadioButton
    lateinit var rdoPie: RadioButton
    lateinit var rdoQ: RadioButton
    lateinit var ImgAndroid: ImageView
    lateinit var BtnEnd: Button
    lateinit var BtnRestart: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        Text1 = findViewById<TextView>(R.id.Text1)
        switch1 = findViewById<Switch>(R.id.switch1)

        Text2 = findViewById<TextView>(R.id.Text2)
        Rgroup1 = findViewById<RadioGroup>(R.id.Rgroup1)
        rdoOreo = findViewById<RadioButton>(R.id.rdoOreo)
        rdoPie = findViewById<RadioButton>(R.id.rdoPie)
        rdoQ = findViewById<RadioButton>(R.id.rdoQ)
        ImgAndroid = findViewById<ImageView>(R.id.ImgAndroid)

        BtnEnd = findViewById<Button>(R.id.BtnEnd)
        BtnRestart = findViewById<Button>(R.id.BtnRestart)

        ImgAndroid.setImageDrawable(null)

        switch1.setOnCheckedChangeListener { compoundButton, onSwitch ->
            if(onSwitch) {
                Text2.visibility = android.view.View.VISIBLE
                Rgroup1.visibility = android.view.View.VISIBLE
                BtnEnd.visibility = android.view.View.VISIBLE
                BtnRestart.visibility = android.view.View.VISIBLE
                ImgAndroid.visibility = android.view.View.VISIBLE

                Rgroup1.clearCheck()
                ImgAndroid.setImageDrawable(null)
            } else {
                Text2.visibility = android.view.View.INVISIBLE
                Rgroup1.visibility = android.view.View.INVISIBLE
                BtnEnd.visibility = android.view.View.INVISIBLE
                BtnRestart.visibility = android.view.View.INVISIBLE
                ImgAndroid.visibility = android.view.View.INVISIBLE
            }
        }

        Rgroup1.setOnCheckedChangeListener { group, checkedId ->
            when(checkedId){
                R.id.rdoOreo -> ImgAndroid.setImageResource(R.drawable.oreo)
                R.id.rdoPie -> ImgAndroid.setImageResource(R.drawable.pie)
                R.id.rdoQ -> ImgAndroid.setImageResource(R.drawable.q10)
                else -> ImgAndroid.setImageDrawable(null)
            }
        }

        BtnEnd.setOnClickListener {
            ActivityCompat.finishAffinity(this)
            exitProcess(0)
        }

        BtnRestart.setOnClickListener {
            recreate()
            switch1.isChecked = false
        }
    }
}
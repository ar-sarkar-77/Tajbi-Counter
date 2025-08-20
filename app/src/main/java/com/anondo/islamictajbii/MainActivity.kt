package com.anondo.islamictajbii

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    lateinit var txtCount : TextView
    lateinit var txtTV : TextView
    lateinit var btnAdd : Button
    lateinit var btnReset : Button
    private var Count = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        txtCount = findViewById(R.id.txtCount)
        txtTV = findViewById(R.id.txtTV)
        btnAdd = findViewById(R.id.btnAdd)
        btnReset = findViewById(R.id.btnReset)

        btnAdd.setOnClickListener{
            Count++
            txtCount.text = ""+Count
            if (Count==0 && Count<=34){
                txtTV.setText("আল্লাহু আকবার")
                txtCount.setTextColor(Color.YELLOW)
            }
            else if (Count>34 && Count<=77){
                txtTV.setText("আল-হামদু লিল্লাহ")
                txtCount.setTextColor(Color.MAGENTA)
            }
            else if(Count>77 && Count<=99){
                txtTV.setText("সুবহানাল্লাহ")
                txtCount.setTextColor(Color.BLACK)
            }
            else if (Count>=100){
                Count = 0
                txtCount.setText("0")
                txtCount.setTextColor(Color.RED)
                txtTV.setText("আল্লাহু আকবার")
            }
        }
        btnReset.setOnClickListener{
            Count = 0
            txtCount.setText("0")
            txtCount.setTextColor(Color.RED)
            txtTV.setText("আল্লাহু আকবার")
        }



    }
}
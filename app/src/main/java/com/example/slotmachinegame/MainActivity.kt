package com.example.slotmachinegame

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.slotmachinegame.databinding.ActivityMainBinding
import com.example.slotmachinegame.imageviewscrolling.IEventEnd
import kotlin.random.Random
import kotlin.random.nextInt

class MainActivity : AppCompatActivity(), IEventEnd {
    private lateinit var binding: ActivityMainBinding
    override fun eventEnd(result: Int, count: Int) {
        if (countDown <2){
            countDown++
        }else{
            countDown=0
            Log.d("check", "eventEnd: ${binding.slot1.value} ${binding.slot2.value} ${binding.slot3.value}")
        }
    }
    var countDown =0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.slot1.setEventEnd(this@MainActivity)
        binding.slot2.setEventEnd(this@MainActivity)
        binding.slot3.setEventEnd(this@MainActivity)

        binding.btn.setOnClickListener {
            binding.slot1.setValueRandom(Random.nextInt(6), Random.nextInt(15-5+1)+5)
            binding.slot2.setValueRandom(Random.nextInt(6), Random.nextInt(15-5+1)+5)
            binding.slot3.setValueRandom(Random.nextInt(6), Random.nextInt(15-5+1)+5)


        }
    }
}
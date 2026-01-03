package com.example.kinoapp

import android.os.Bundle
import android.os.Handler
import android.os.VibrationEffect
import android.service.autofill.Dataset
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.example.kinoapp.adapter.SilderAdapter
import com.example.kinoapp.databinding.ActivityMainBinding
import com.example.kinoapp.model.SilderItems
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var database: FirebaseDatabase
    private val silderHandle = Handler()
    private val silderRunnable = Runnable {
        binding.viewPager2.currentItem = binding.viewPager2.currentItem + 1

    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        database = FirebaseDatabase.getInstance()
        initBanner()

    }

    private fun initBanner() {
        val myRef = database.getReference("Banners")
        binding.progressBarSilder.visibility = View.VISIBLE

        myRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val lists = mutableListOf<SilderItems>()
                for (i in snapshot.children) {
                    val list = i.getValue(SilderItems::class.java)
                    if (list != null) {
                        lists.add(list)
                    }
                }
                binding.progressBarSilder.visibility = View.GONE
                banners(lists)
            }

            override fun onCancelled(error: DatabaseError) {
                binding.progressBarSilder.visibility = View.GONE
                Toast.makeText(
                    this@MainActivity,
                    "Bannerlar yuklanmadi",
                    Toast.LENGTH_SHORT
                ).show()
            }


        })

    }

    private fun banners(list: MutableList<SilderItems>) {
        binding.viewPager2.adapter = SilderAdapter(list, binding.viewPager2)
        binding.viewPager2.clipToPadding = false
        binding.viewPager2.clipChildren = false
        binding.viewPager2.offscreenPageLimit = 3
        binding.viewPager2.getChildAt(0).overScrollMode = RecyclerView.OVER_SCROLL_NEVER

        val compositePageTransformer = CompositePageTransformer().apply {
            addTransformer(MarginPageTransformer(40))
            addTransformer { page, position ->
                val r = 1 - Math.abs(position)
                page.scaleY = 0.85f + r * 0.14f


            }
        }
        binding.viewPager2.setPageTransformer(compositePageTransformer)
        binding.viewPager2.currentItem = 1
        binding.viewPager2.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                silderHandle.removeCallbacks(silderRunnable)

            }
        })

    }
}

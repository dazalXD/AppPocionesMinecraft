package com.example.consumodeapies

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.consumodeapies.adapter.PocionAdapter
import com.example.consumodeapies.api.RetrofitClient
import com.example.consumodeapies.data.Posion
import com.example.consumodeapies.ui.DetalleActivity
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var loadingContainer: LinearLayout
    private lateinit var loadingText: TextView
    private lateinit var updateButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recycler = findViewById(R.id.recyclerPosiones)
        loadingContainer = findViewById(R.id.loading_container)
        loadingText = findViewById(R.id.loading_text)
        updateButton = findViewById(R.id.update_button)

        recycler.layoutManager = LinearLayoutManager(this)

        updateButton.setOnClickListener {
            fetchPotions()
        }

        fetchPotions()
    }

    private fun fetchPotions() {
        lifecycleScope.launch {
            showLoading(true)
            try {
                val lista: List<Posion> =
                    RetrofitClient.apiService.getPositivePotions() + RetrofitClient.apiService.getNegativePotions()
                lista.also {
                    Log.d("Lista", it.toString())
                }
                recycler.adapter = PocionAdapter(lista) { item ->
                    val intent = Intent(this@MainActivity, DetalleActivity::class.java)
                    intent.putExtra("posion", item)
                    startActivity(intent)
                }
                showLoading(false)
                recycler.visibility = View.VISIBLE
            } catch (e: Exception) {
                e.printStackTrace()
                showError()
            }
        }
    }

    private fun showLoading(isLoading: Boolean) {
        if (isLoading) {
            loadingContainer.visibility = View.VISIBLE
            loadingText.text = "Cargando pociones..."
            updateButton.visibility = View.GONE
            recycler.visibility = View.GONE
        } else {
            loadingContainer.visibility = View.GONE
        }
    }

    private fun showError() {
        loadingContainer.visibility = View.VISIBLE
        loadingText.text = "Error al cargar las pociones"
        updateButton.visibility = View.VISIBLE
        recycler.visibility = View.GONE
    }
}

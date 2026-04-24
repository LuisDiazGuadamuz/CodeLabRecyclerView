package com.example.recyclerviewcodelab

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recyclerviewcodelab.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: CourseAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        loadDummyData()

        // El ID en tu layout es 'main', pero tu layout actual usa un LinearLayout sin ID.
        // Vamos a aplicar el padding al root view directamente si es necesario.
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupRecyclerView() {
        adapter = CourseAdapter { course ->
            Toast.makeText(this, "Click en: ${course.title}", Toast.LENGTH_SHORT).show()
        }
        
        // Usamos el ID correcto de tu layout: recyclerViewCourses
        binding.recyclerViewCourses.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewCourses.adapter = adapter
    }

    private fun loadDummyData() {
        val courses = listOf(
            Course(1, "Kotlin Básico", "Programación", "Principiante"),
            Course(2, "Android con Compose", "Móvil", "Intermedio"),
            Course(3, "Arquitectura MVVM", "Móvil", "Avanzado"),
            Course(4, "Firebase para Android", "Backend", "Intermedio"),
            Course(5, "Testing Unitario", "Calidad", "Avanzado")
        )
        adapter.submitList(courses)
    }
}

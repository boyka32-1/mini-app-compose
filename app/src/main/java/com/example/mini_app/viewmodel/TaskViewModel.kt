package com.example.mini_app.viewmodel

import androidx.lifecycle.ViewModel
import com.example.mini_app.model.Task

class TaskViewModel : ViewModel() {

    val tasks = listOf(
        Task(
            id = 1,
            title = "Comprar comida",
            description = "Ir al supermercado y comprar alimentos."
        ),
        Task(
            id = 2,
            title = "Hacer la tarea",
            description = "Completar la práctica de Android Studio."
        ),
        Task(
            id = 3,
            title = "Estudiar Compose",
            description = "Repasar Navigation y ViewModel."
        ),
        Task(
            id = 4,
            title = "Ir al gimnasio",
            description = "Entrenar durante una hora."
        ),
        Task(
            id = 5,
            title = "Leer un libro",
            description = "Leer 20 páginas."
        )
    )

    fun getTaskById(id: Int): Task? {
        return tasks.find { it.id == id }
    }
}
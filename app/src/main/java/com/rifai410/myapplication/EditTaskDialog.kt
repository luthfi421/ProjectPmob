package com.rifai410.myapplication

import android.content.Context
import android.view.LayoutInflater
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.google.firebase.database.DatabaseReference
import com.rifai410.myapplication.databinding.DialogAddTaskBinding

class EditTaskDialog(private val context: Context, private val tasksRef: DatabaseReference) {

    fun show(task: Task) {
        val binding = DialogAddTaskBinding.inflate(LayoutInflater.from(context))

        binding.editTitle.setText(task.title)
        binding.editDescription.setText(task.description)
        binding.editDeadline.setText(task.deadline)

        val dialog = AlertDialog.Builder(context)
            .setTitle("Edit Task")
            .setView(binding.root)
            .setPositiveButton("Update") { _, _ ->
                val title = binding.editTitle.text.toString()
                val description = binding.editDescription.text.toString()
                val deadline = binding.editDeadline.text.toString()

                if (title.isNotEmpty()) {
                    val updatedTask = task.copy(title = title, description = description, deadline = deadline)
                    tasksRef.child(task.id ?: "").setValue(updatedTask)
                } else {
                    Toast.makeText(context, "Title cannot be empty", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .create()

        dialog.show()
    }
}
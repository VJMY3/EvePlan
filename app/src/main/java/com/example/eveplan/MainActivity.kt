package com.example.eveplan

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.lifecycleScope
import com.example.eveplan.R
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    // Define the event templates with detailed prompts for the AI
    private val eventTemplates = mapOf(
        "Birthday Party" to "Plan a fun birthday party for 50 guests. Include ideas for a theme, decorations, cake, food, and games. Provide a simple timeline and budget estimate.",
        "Wedding Reception" to "Create a detailed plan for a wedding reception for 150 people. Include a schedule of events, suggestions for catering, music, and a seating arrangement guide.",
        "Health Camp" to "Outline a plan for a one-day community health camp in a rural area. Detail the required medical staff, necessary supplies, promotional strategies for the local community, and a patient flow process.",
        "School Annual Day" to "Plan a school annual day event. Suggest a theme, list of potential cultural programs (dances, plays), prize distribution ceremony plan, and roles for student volunteers."
    )

    private lateinit var eventPromptEditText: EditText
    private lateinit var planResultTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        eventPromptEditText = findViewById(R.id.eventPromptEditText)
        planResultTextView = findViewById(R.id.planResultTextView)
        val getPlanButton = findViewById<Button>(R.id.getPlanButton)
        val eventTemplatesButton = findViewById<Button>(R.id.eventTemplatesButton) // New button

        // Listener for the Event Templates button
        eventTemplatesButton.setOnClickListener {
            showTemplateDialog()
        }

        getPlanButton.setOnClickListener {
            val prompt = eventPromptEditText.text.toString()
            if (prompt.isNotBlank()) {
                planResultTextView.text = "Generating your plan, please wait..."
                lifecycleScope.launch {
                    val plan = GeminiPlannerService.getEventPlan(prompt)
                    planResultTextView.text = plan
                }
            }
        }
    }

    private fun showTemplateDialog() {
        val templateNames = eventTemplates.keys.toTypedArray()

        AlertDialog.Builder(this)
            .setTitle("Choose an Event Template")
            .setItems(templateNames) { dialog, which ->
                // Get the selected template name
                val selectedTemplate = templateNames[which]
                // Get the corresponding detailed prompt from our map
                val prompt = eventTemplates[selectedTemplate]
                // Set the prompt in the EditText field
                eventPromptEditText.setText(prompt)
            }
            .setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }
            .create()
            .show()
    }
}

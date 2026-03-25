package com.example.assigment1

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var editTextTimeOfDay: EditText
    private lateinit var buttonGetSuggestion: Button
    private lateinit var textViewSuggestion: TextView
    private lateinit var buttonReset: Button

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // initialize views

        editTextTimeOfDay = findViewById(R.id.editTextTimeOfDay)
        buttonGetSuggestion = findViewById(R.id.buttonGetSuggestion)
        textViewSuggestion = findViewById(R.id.textViewSuggestion)
        buttonReset = findViewById(R.id.buttonReset)


        // set up onClick listener for Get Suggestion button

        buttonGetSuggestion.setOnClickListener {
            val timeOfDay = editTextTimeOfDay.text.toString().trim().lowercase()


            // Get suggestion based on input time of day

            val suggestion = getSocialSparkSuggestion(timeOfDay)

            if (suggestion.isNotEmpty())

            textViewSuggestion.text = suggestion

         else{

        Toast.makeText(this,"please enter a valid time of day(Morning,Afternoon," +
                "etc)", Toast.LENGTH_SHORT).show()

    }
}


//Set up onClick listener for Reset button

buttonReset.setOnClickListener{
    editTextTimeOfDay.text.clear()
    textViewSuggestion.text = "suggestion will appear here"

}
}


        //Funtion to provide a suggestion based on the input time of day
        private fun getSocialSparkSuggestion(timeOfDay: String): String{
            return when (timeOfDay) {
                "morning" -> "send a 'good morning'text to a family member."
                "mid-morning" -> "Reach out to a collegue with a quick'Thank you."
                "afternoon" -> "share a funny meme or interesting link with a friend."
                "afternoon snack time" -> "send a quick'thinkinh of you'message."
                "dinner" -> "call a friend or relative for a 5-minute catch-up."
                "after dinner", "night" -> "Leave a thoughful comment on a friend's post."
                else -> ""//Return empty if invalid input
            }
        }

}
    

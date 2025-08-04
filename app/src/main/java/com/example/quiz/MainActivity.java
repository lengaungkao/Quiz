package com.example.quiz;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etQuestion;
    private RadioGroup radioGroup;
    private RadioButton radioButton1, radioButton2, radioButton3, radioButton4;
    private Button btnSubmit;

    private int currentQuestionIndex = 0;

    private String[] questions = {
            "What is the past tense of 'go'?",
            "Which word is spelled correctly?",
            "What is the plural of 'mouse'?",
            "Choose the synonym of 'happy'.",
            "Which is an adjective?",
            "Identify the verb in this sentence: 'She runs fast.'",
            "What is the opposite of 'hot'?",
            "Which word is a preposition?",
            "What is the comparative form of 'good'?",
            "Which sentence is correct?",
            "What is the antonym of 'begin'?",
            "Which word is a conjunction?",
            "Choose the correct spelling:",
            "Which is a pronoun?",
            "What is the superlative form of 'fast'?",
            "Which one is an interjection?",
            "Which word means the same as 'small'?",
            "Identify the adverb: 'He quickly finished the race.'",
            "What is the past participle of 'eat'?",
            "What is the correct article: '___ apple a day keeps the doctor away.'",
            "Which of the following is a proper noun?",
            "Select the correct sentence:",
            "What type of word is 'truth'?",
            "Which is a synonym of 'intelligent'?",
            "What is the opposite of 'always'?",
            "What is the correct plural of 'child'?",
            "Which is an abstract noun?",
            "What is a homophone for 'sea'?",
            "Choose the correct verb form: 'She ___ to school every day.'",
            "Which is a compound word?",
            "Choose the correct sentence:",
            "What is the past tense of 'write'?",
            "Identify the adjective in: 'The red ball bounced.'",
            "Which is an interrogative sentence?",
            "What is the base form of 'drank'?",
            "What is the noun in: 'The cat slept on the sofa.'",
            "Which is a correct possessive form?",
            "What part of speech is 'beautifully'?",
            "Which sentence uses punctuation correctly?",
            "What is the synonym of 'angry'?"
    };

    private String[][] options = {
            {"gos", "went", "will go", "goed"},
            {"recieve", "receive", "receeve", "receiv"},
            {"mouses", "mices", "mouse", "mice"},
            {"sad", "angry", "joyful", "bored"},
            {"run", "quick", "slowly", "happily"},
            {"fast", "runs", "she", "race"},
            {"cold", "warm", "cool", "low"},
            {"under", "fast", "running", "joy"},
            {"gooder", "more good", "better", "best"},
            {"She go to school.", "She goes to school.", "She going to school.", "She gone to school."},
            {"finish", "end", "start", "pause"},
            {"but", "run", "fast", "blue"},
            {"acommodate", "accommodate", "acomodate", "accomadate"},
            {"cat", "he", "quickly", "blue"},
            {"faster", "fastest", "more fast", "most fast"},
            {"run", "wow", "fast", "yes"},
            {"tiny", "huge", "slow", "dark"},
            {"He", "quickly", "race", "finished"},
            {"ate", "eaten", "eated", "eating"},
            {"A", "An", "The", "No"},
            {"john", "car", "london", "boy"},
            {"They is happy.", "They are happy.", "They am happy.", "They be happy."},
            {"verb", "adjective", "noun", "adverb"},
            {"dull", "bright", "smart", "silent"},
            {"never", "often", "sometimes", "rarely"},
            {"childs", "children", "childes", "childrens"},
            {"happiness", "table", "pencil", "sun"},
            {"see", "si", "sea", "se"},
            {"go", "goes", "going", "gone"},
            {"sunshine", "sun", "shine", "sun light"},
            {"He is my friend.", "Him is my friend.", "He am my friend.", "His is my friend."},
            {"written", "wrote", "write", "writing"},
            {"ball", "red", "bounced", "the"},
            {"Where are you?", "You are here.", "I am late.", "We are friends."},
            {"drink", "drinks", "drunken", "drinked"},
            {"cat", "on", "slept", "sofa"},
            {"dogs'", "dog's", "dogs", "doges"},
            {"verb", "noun", "adverb", "pronoun"},
            {"I like pizza, too.", "I like pizza too.", "I like, pizza too.", "I, like pizza too."},
            {"mad", "glad", "sad", "angry"}
    };

    private String[] correctAnswers = { "went",
            "receive",
            "mice",
            "joyful",
            "quick",
            "runs",
            "cold",
            "under",
            "better",
            "She goes to school.",
            "end",
            "but",
            "accommodate",
            "he",
            "fastest",
            "wow",
            "tiny",
            "quickly",
            "eaten",
            "An",
            "london",
            "They are happy.",
            "noun",
            "smart",
            "never",
            "children",
            "happiness",
            "sea",
            "goes",
            "sunshine",
            "He is my friend.",
            "wrote",
            "red",
            "Where are you?",
            "drink",
            "cat",
            "dog's",
            "adverb",
            "I like pizza, too.",
            "angry",};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initIds();
        loadQuestion();
        btnSubmit.setOnClickListener(v -> checkAnswer());
    }

    private void loadQuestion() {
        etQuestion.setText(questions[currentQuestionIndex]);
        radioButton1.setText(options[currentQuestionIndex][0]);
        radioButton2.setText(options[currentQuestionIndex][1]);
        radioButton3.setText(options[currentQuestionIndex][2]);
        radioButton4.setText(options[currentQuestionIndex][3]);
        radioGroup.clearCheck();
    }

    private void checkAnswer() {
        int selectedId = radioGroup.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Please select and answer", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton selectedRadio = findViewById(selectedId);
        String selectedText = selectedRadio.getText().toString();
        
        if (selectedText.equals((correctAnswers[currentQuestionIndex]))){
            Toast.makeText(this, "Correct ✅", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Wrong ❌ Correct", Toast.LENGTH_SHORT).show();
        }

        currentQuestionIndex++;
        if (currentQuestionIndex < questions.length) {
            loadQuestion();
        } else {
            Toast.makeText(this, "", Toast.LENGTH_SHORT).show();
            currentQuestionIndex = 0;
            loadQuestion();
        }
    }

    private void initIds() {
        etQuestion = findViewById(R.id.etQuestion);
        radioGroup = findViewById(R.id.radioGroup);
        radioButton1 = findViewById(R.id.radioButton1);
        radioButton2 = findViewById(R.id.radioButton2);
        radioButton3 = findViewById(R.id.radioButton3);
        radioButton4 = findViewById(R.id.radioButton4);
        btnSubmit = findViewById(R.id.btnSubmit);

    }
}
package com.example.quizapp;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    static class Question {
        String text;
        String[] options;
        int answer;
        Question(String t, int a, String... o) { text = t; answer = a; options = o; }
    }

    private static final int DEFAULT = Color.parseColor("#6750A4");
    private static final int GREEN = Color.parseColor("#2E7D32");
    private static final int RED = Color.parseColor("#C62828");

    private final List<Question> questions = new ArrayList<>();
    private int index = 0, correct = 0, correctIndex = 0;
    private boolean answered = false;

    private View welcomeLayout, quizLayout, resultLayout;
    private TextView tvCounter, tvQuestion, tvScore, tvCorrect, tvWrong;
    private Button btnNext;
    private Button[] opts = new Button[4];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        welcomeLayout = findViewById(R.id.welcomeLayout);
        quizLayout = findViewById(R.id.quizLayout);
        resultLayout = findViewById(R.id.resultLayout);
        tvCounter = findViewById(R.id.tvCounter);
        tvQuestion = findViewById(R.id.tvQuestion);
        tvScore = findViewById(R.id.tvScore);
        tvCorrect = findViewById(R.id.tvCorrect);
        tvWrong = findViewById(R.id.tvWrong);
        btnNext = findViewById(R.id.btnNext);
        opts[0] = findViewById(R.id.btnOpt1);
        opts[1] = findViewById(R.id.btnOpt2);
        opts[2] = findViewById(R.id.btnOpt3);
        opts[3] = findViewById(R.id.btnOpt4);

        loadQuestions();

        findViewById(R.id.btnStart).setOnClickListener(v -> startQuiz());
        findViewById(R.id.btnRestart).setOnClickListener(v -> startQuiz());
        btnNext.setOnClickListener(v -> nextQuestion());

        for (int i = 0; i < 4; i++) {
            final int choice = i;
            opts[i].setOnClickListener(v -> onAnswer(choice));
        }
    }

    private void loadQuestions() {
        questions.add(new Question("What is the capital of India?", 0,
                "New Delhi", "Mumbai", "Kolkata", "Chennai"));
        questions.add(new Question("Which planet is called the Red Planet?", 1,
                "Venus", "Mars", "Jupiter", "Saturn"));
        questions.add(new Question("Who wrote the Indian national anthem?", 2,
                "Bankim Chandra Chatterjee", "Sarojini Naidu", "Rabindranath Tagore", "Premchand"));
        questions.add(new Question("Which is the largest ocean?", 3,
                "Atlantic", "Indian", "Arctic", "Pacific"));
        questions.add(new Question("H2O is the chemical formula of?", 0,
                "Water", "Oxygen", "Hydrogen", "Salt"));
        questions.add(new Question("How many continents are there?", 2,
                "5", "6", "7", "8"));
        questions.add(new Question("Who is known as the Father of the Nation in India?", 1,
                "Jawaharlal Nehru", "Mahatma Gandhi", "Subhas Chandra Bose", "Sardar Patel"));
        questions.add(new Question("Which gas do plants absorb from the air?", 3,
                "Oxygen", "Nitrogen", "Hydrogen", "Carbon dioxide"));
        questions.add(new Question("What is the national animal of India?", 0,
                "Tiger", "Lion", "Elephant", "Leopard"));
        questions.add(new Question("Which is the fastest land animal?", 2,
                "Horse", "Lion", "Cheetah", "Deer"));
    }

    private void startQuiz() {
        Collections.shuffle(questions);
        index = 0;
        correct = 0;
        welcomeLayout.setVisibility(View.GONE);
        resultLayout.setVisibility(View.GONE);
        quizLayout.setVisibility(View.VISIBLE);
        showQuestion();
    }

    private void showQuestion() {
        answered = false;
        Question q = questions.get(index);
        tvCounter.setText("Question " + (index + 1) + " of " + questions.size());
        tvQuestion.setText(q.text);

        String right = q.options[q.answer];
        List<String> list = new ArrayList<>(Arrays.asList(q.options));
        Collections.shuffle(list);
        correctIndex = list.indexOf(right);

        for (int i = 0; i < 4; i++) {
            opts[i].setText(list.get(i));
            opts[i].setBackgroundTintList(ColorStateList.valueOf(DEFAULT));
        }
        btnNext.setEnabled(false);
        btnNext.setText(index == questions.size() - 1 ? "Finish" : "Next");
    }

    private void onAnswer(int choice) {
        if (answered) return;
        answered = true;
        if (choice == correctIndex) {
            correct++;
        } else {
            opts[choice].setBackgroundTintList(ColorStateList.valueOf(RED));
        }
        opts[correctIndex].setBackgroundTintList(ColorStateList.valueOf(GREEN));
        btnNext.setEnabled(true);
    }

    private void nextQuestion() {
        index++;
        if (index < questions.size()) {
            showQuestion();
        } else {
            showResult();
        }
    }

    private void showResult() {
        quizLayout.setVisibility(View.GONE);
        resultLayout.setVisibility(View.VISIBLE);
        int total = questions.size();
        tvScore.setText("Score: " + correct + " / " + total);
        tvCorrect.setText("Correct: " + correct);
        tvWrong.setText("Incorrect: " + (total - correct));
    }
}
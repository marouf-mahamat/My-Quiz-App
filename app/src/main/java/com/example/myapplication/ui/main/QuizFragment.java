package com.example.myapplication.ui.main;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.example.myapplication.R;
import com.example.myapplication.databinding.FragmentQuizBinding;

public class QuizFragment extends Fragment {

    private static final int QUESTION_COUNT = 20;

    private FragmentQuizBinding binding;
    private int index = 0;
    private int score = 0;

    private Question[] questions;
    private long seed = System.currentTimeMillis(); // change à chaque partie

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentQuizBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Retrouver la progression après une rotation
        if (savedInstanceState != null) {
            index = savedInstanceState.getInt("index");
            score = savedInstanceState.getInt("score");
            seed = savedInstanceState.getLong("seed");
        }

        // Tirer 20 questions au hasard
        questions = QuestionBank.draw(QUESTION_COUNT, seed);

        Button[] buttons = {binding.buttonAnswer1, binding.buttonAnswer2, binding.buttonAnswer3};
        for (int i = 0; i < buttons.length; i++) {
            final int choice = i;
            buttons[i].setOnClickListener(v -> answer(choice));
        }

        showQuestion();
    }

    private void showQuestion() {
        Question q = questions[index];
        binding.textProgress.setText("Question " + (index + 1) + " / " + questions.length);
        binding.textQuestion.setText(q.text);
        binding.buttonAnswer1.setText(q.answers[0]);
        binding.buttonAnswer2.setText(q.answers[1]);
        binding.buttonAnswer3.setText(q.answers[2]);
    }

    private void answer(int choice) {
        if (index >= questions.length) return; // évite un double clic à la fin

        boolean correct = choice == questions[index].correct;
        if (correct) score++;
        Toast.makeText(requireContext(),
                correct ? "Bonne réponse !" : "Mauvaise réponse",
                Toast.LENGTH_SHORT).show();

        index++;
        if (index < questions.length) {
            showQuestion();
        } else {
            showResult();
        }
    }

    private void showResult() {
        Bundle bundle = new Bundle();
        bundle.putString("player_name", requireArguments().getString("player_name"));
        bundle.putInt("score", score);
        bundle.putInt("total", questions.length);

        ResultFragment result = new ResultFragment();
        result.setArguments(bundle);

        FragmentManager fm = getParentFragmentManager();
        fm.popBackStack(); // retire le quiz terminé de l'historique
        fm.beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.fragment_container, result)
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("index", index);
        outState.putInt("score", score);
        outState.putLong("seed", seed);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
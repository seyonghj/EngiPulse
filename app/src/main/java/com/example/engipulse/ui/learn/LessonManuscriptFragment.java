package com.example.engipulse.ui.learn;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.engipulse.databinding.FragmentLessonManuscriptBinding;
import com.example.engipulse.model.Lesson;
import com.example.engipulse.viewmodel.ProgressViewModel;
import com.google.gson.Gson;

public class LessonManuscriptFragment extends Fragment {
    private FragmentLessonManuscriptBinding binding;
    private ProgressViewModel progressViewModel;
    private Lesson lesson;

    public static LessonManuscriptFragment newInstance(Lesson lesson) {
        LessonManuscriptFragment fragment = new LessonManuscriptFragment();
        Bundle args = new Bundle();
        args.putString("arg_lesson_json", new Gson().toJson(lesson));
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            String json = getArguments().getString("arg_lesson_json");
            lesson = new Gson().fromJson(json, Lesson.class);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentLessonManuscriptBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        progressViewModel = new ViewModelProvider(this).get(ProgressViewModel.class);

        if (lesson != null) {
            binding.textManuscriptTitle.setText(lesson.getTitle());
            binding.textHook.setText(lesson.getHook());
            binding.textCoreIdea.setText(lesson.getCoreIdea());
            binding.textVisuals.setText(lesson.getVisuals());
            binding.textWorkedExample.setText(lesson.getWorkedExample());
            binding.textCheckUnderstanding.setText(lesson.getCheckUnderstanding());
            binding.textRealWorld.setText(lesson.getRealWorldConnection());
            binding.textKeyTakeaway.setText(lesson.getKeyTakeaway());

            binding.btnMarkCompleteManuscript.setOnClickListener(v -> {
                progressViewModel.markCompleted(lesson.getId());
                Toast.makeText(getContext(), "Lesson marked as completed!", Toast.LENGTH_SHORT).show();
            });
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

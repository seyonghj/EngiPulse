package com.example.engipulse.ui.learn;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.engipulse.R;
import com.example.engipulse.databinding.FragmentTopicDetailBinding;
import com.example.engipulse.model.Lesson;
import com.example.engipulse.model.Topic;
import com.example.engipulse.viewmodel.LearnViewModel;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

public class TopicDetailFragment extends Fragment {
    private FragmentTopicDetailBinding binding;
    private LearnViewModel viewModel;
    private LessonAdapter lessonAdapter;
    private Topic topic;

    public static TopicDetailFragment newInstance(Topic topic) {
        TopicDetailFragment fragment = new TopicDetailFragment();
        Bundle args = new Bundle();
        args.putString("arg_topic_json", new Gson().toJson(topic));
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            String json = getArguments().getString("arg_topic_json");
            topic = new Gson().fromJson(json, Topic.class);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentTopicDetailBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(LearnViewModel.class);

        if (topic != null) {
            binding.textTopicTitle.setText(topic.getTitle());
        }

        lessonAdapter = new LessonAdapter();
        binding.recyclerLessons.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerLessons.setAdapter(lessonAdapter);

        viewModel.getLessonsLiveData().observe(getViewLifecycleOwner(), allLessons -> {
            if (allLessons != null && topic != null && topic.getLessonIds() != null) {
                List<Lesson> topicLessons = new ArrayList<>();
                for (Lesson l : allLessons) {
                    if (topic.getLessonIds().contains(l.getId())) {
                        topicLessons.add(l);
                    }
                }
                lessonAdapter.setLessons(topicLessons);
            }
        });

        lessonAdapter.setOnLessonClickListener(lesson -> {
            LessonManuscriptFragment manuscriptFragment = LessonManuscriptFragment.newInstance(lesson);
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.nav_host_container, manuscriptFragment)
                    .addToBackStack(null)
                    .commit();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

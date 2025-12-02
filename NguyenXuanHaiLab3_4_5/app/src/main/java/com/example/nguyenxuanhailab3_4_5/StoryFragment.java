package com.example.nguyenxuanhailab3_4_5;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class StoryFragment extends Fragment {

    private static final String ARG_STORY = "story";
    private Story story;

    public static StoryFragment newInstance(Story story) {
        StoryFragment fragment = new StoryFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_STORY, story);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            story = (Story) getArguments().getSerializable(ARG_STORY);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_story, container, false);

        TextView tvTitle = view.findViewById(R.id.tv_story_title);
        TextView tvContent = view.findViewById(R.id.tv_story_content);

        if (story != null) {
            tvTitle.setText(story.getTitle());
            tvContent.setText(story.getContent());
        }

        return view;
    }
}
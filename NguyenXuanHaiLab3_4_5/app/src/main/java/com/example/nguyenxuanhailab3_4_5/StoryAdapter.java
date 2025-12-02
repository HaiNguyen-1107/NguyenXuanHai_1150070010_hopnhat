package com.example.nguyenxuanhailab3_4_5;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class StoryAdapter extends RecyclerView.Adapter<StoryAdapter.ViewHolder> {

    private List<Story> stories;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Story story);
    }

    public StoryAdapter(List<Story> stories, OnItemClickListener listener) {
        this.stories = stories;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_story, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Story story = stories.get(position);
        holder.tvTitle.setText(story.getTitle());

        // Hiển thị preview (50 ký tự đầu)
        String preview = story.getContent().length() > 50
                ? story.getContent().substring(0, 50) + "..."
                : story.getContent();
        holder.tvPreview.setText(preview);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(story);
            }
        });
    }

    @Override
    public int getItemCount() {
        return stories.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView tvTitle;
        public TextView tvPreview;

        public ViewHolder(View view) {
            super(view);
            tvTitle = view.findViewById(R.id.tv_story_title);
            tvPreview = view.findViewById(R.id.tv_story_preview);
        }
    }
}
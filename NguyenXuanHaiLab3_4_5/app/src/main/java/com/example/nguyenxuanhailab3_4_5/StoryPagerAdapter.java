package com.example.nguyenxuanhailab3_4_5;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.List;

public class StoryPagerAdapter extends FragmentStateAdapter {

    private List<Story> stories;

    public StoryPagerAdapter(@NonNull FragmentActivity fragmentActivity, List<Story> stories) {
        super(fragmentActivity);
        this.stories = stories;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return StoryFragment.newInstance(stories.get(position));
    }

    @Override
    public int getItemCount() {
        return stories.size();
    }
}
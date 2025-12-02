package com.example.nguyenxuanhailab4th;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private String topicName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        showFrg(new M000SplashFrg());
    }

    private void showFrg(Fragment frg) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.ln_main, frg, null)
                .commit();
    }

    public void gotoM001Screen() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.ln_main, new M001TopicFrg(), null)
                .commit();
    }

    public void gotoM002Screen(String topicName) {
        this.topicName = topicName;

        // Tạo fragment danh sách truyện
        M002StoryFrg frg = new M002StoryFrg();
        frg.setTopicName(topicName);
        showFrg(frg);

        // Toast.makeText(this, "Đã chọn chủ đề: " + topicName, Toast.LENGTH_SHORT).show();
    }

    public void backToM001Screen() {
        gotoM001Screen();
    }

    public void gotoM003Screen(ArrayList<StoryEntity> listStory, StoryEntity story) {
        // Tạo fragment chi tiết truyện
        M003DetailStoryFrg frg = new M003DetailStoryFrg();
        frg.setData(topicName, listStory, story);
        showFrg(frg);
    }
}
package com.example.nguyenxuanhailab3_4_5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;

public class StoryListActivity extends AppCompatActivity {

    private RecyclerView rvStories;
    private StoryAdapter adapter;
    private TextView tvTitle;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_list);

        String categoryName = getIntent().getStringExtra("category_name");

        tvTitle = findViewById(R.id.tv_title);
        btnBack = findViewById(R.id.btn_back);
        rvStories = findViewById(R.id.rv_stories);

        tvTitle.setText(categoryName != null ? categoryName : "Danh sách truyện");
        rvStories.setLayoutManager(new LinearLayoutManager(this));

        // Dữ liệu mẫu cho stories
        List<Story> stories = getStoriesByCategory(categoryName);

        adapter = new StoryAdapter(stories, story -> {
            Intent intent = new Intent(StoryListActivity.this, StoryDetailActivity.class);
            intent.putExtra("story_title", story.getTitle());
            intent.putExtra("story_content", story.getContent());

            startActivity(intent);
        });

        rvStories.setAdapter(adapter);

        btnBack.setOnClickListener(v -> finish());
    }

    private List<Story> getStoriesByCategory(String categoryName) {
        if ("Truyện cười dân gian".equals(categoryName)) {
            return Arrays.asList(
                    new Story("Con muỗi và ông thầy bói",
                            "Một con muỗi bay vào đền thờ. Nó thấy một ông thầy bói đang ngồi thiền. Con muỗi nghĩ: 'Ta sẽ thử tài ông thầy này xem sao.'",
                            categoryName),
                    new Story("Thầy bói xem voi",
                            "Năm ông thầy bói mù xem voi. Ông sờ vòi bảo voi sun sun như con đỉa. Ông sờ ngà bảo voi chần chẫn như cái đòn càn...",
                            categoryName),
                    new Story("Trạng Quỳnh",
                            "Trạng Quỳnh vào chầu vua. Vua hỏi: 'Trạng học rộng tài cao, vậy trẫm hỏi con gì không có xương?'",
                            categoryName)
            );
        } else if ("Truyện cười học đường".equals(categoryName)) {
            return Arrays.asList(
                    new Story("Tại sao gà qua đường",
                            "Một sinh viên triết học hỏi thầy: 'Thưa thầy, tại sao con gà lại qua đường?' Thầy trầm ngâm suy nghĩ...",
                            categoryName),
                    new Story("Bài toán khó",
                            "Thầy giáo: 'Em hãy cho biết 5 cộng 5 bằng mấy?' Học sinh: 'Thưa thầy, bằng 10 ạ.' Thầy giáo: 'Tốt lắm...'",
                            categoryName),
                    new Story("Văn mẫu",
                            "Cô giáo ra đề bài: 'Hãy tả con gà của gia đình em'. Một học sinh viết: 'Nhà em có một con gà...'",
                            categoryName)
            );
        } else if ("Truyện cười gia đình".equals(categoryName)) {
            return Arrays.asList(
                    new Story("Bố mẹ và toán học",
                            "Mẹ hỏi con: 'Con trai, nếu bố con cho con 10.000 đồng, mẹ cho con 10.000 đồng, thì con có bao nhiêu tiền?'",
                            categoryName),
                    new Story("Con dâu và mẹ chồng",
                            "Mẹ chồng hỏi con dâu: 'Sao con nấu cà ri mà không cho cà ri?' Con dâu trả lời: 'Dạ, con tưởng cà ri là...'",
                            categoryName),
                    new Story("Bữa cơm gia đình",
                            "Trong bữa cơm, bé Lan nói: 'Mẹ ơi, con không thích ăn rau.' Mẹ bảo: 'Con phải ăn rau để có vitamin...'",
                            categoryName)
            );
        } else if ("Truyện cười công sở".equals(categoryName)) {
            return Arrays.asList(
                    new Story("Báo cáo cuối năm",
                            "Sếp gọi nhân viên vào phòng: 'Anh làm báo cáo này sai hết rồi! Từ đầu đến cuối không có gì đúng!'",
                            categoryName),
                    new Story("Phỏng vấn xin việc",
                            "Nhà tuyển dụng hỏi: 'Anh có thể làm việc dưới áp lực không?' Ứng viên: 'Dạ được, nhưng tôi thích làm việc...'",
                            categoryName),
                    new Story("Họp công ty",
                            "Trong cuộc họp, giám đốc nói: 'Chúng ta cần tăng năng suất lên 200%!' Một nhân viên hỏi: 'Vậy lương có tăng...'",
                            categoryName)
            );
        } else if ("Truyện cười tình yêu".equals(categoryName)) {
            return Arrays.asList(
                    new Story("Tỏ tình",
                            "Anh chàng tỏ tình: 'Em ơi, anh yêu em nhiều lắm!' Cô gái hỏi: 'Nhiều là bao nhiêu?' Anh chàng: 'Nhiều là...'",
                            categoryName),
                    new Story("Hẹn hò lần đầu",
                            "Trong buổi hẹn hò đầu tiên, anh chàng nói: 'Anh thích em vì em rất tự nhiên.' Cô gái: 'Thật à? Anh không thấy...'",
                            categoryName),
                    new Story("Cãi nhau",
                            "Cặp đôi cãi nhau. Cô gái nói: 'Anh không hiểu em chút nào!' Chàng trai: 'Em nói đúng, nhưng anh đang cố gắng...'",
                            categoryName)
            );
        } else {
            return Arrays.asList(
                    new Story("Truyện cười 1", "Nội dung truyện cười 1...", categoryName),
                    new Story("Truyện cười 2", "Nội dung truyện cười 2...", categoryName),
                    new Story("Truyện cười 3", "Nội dung truyện cười 3...", categoryName)
            );
        }
    }
}
package com.example.nguyenxuanhailab3_4_5;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Arrays;
import java.util.List;

public class StoryDetailActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private StoryPagerAdapter adapter;
    private ImageView ivBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_detail);

        viewPager = findViewById(R.id.view_pager);
        ivBack = findViewById(R.id.iv_back);


        List<Story> stories = Arrays.asList(
                new Story("Con muỗi và ông thầy bói",
                        "Một con muỗi bay vào đền thờ. Nó thấy một ông thầy bói đang ngồi thiền. Con muỗi nghĩ: 'Ta sẽ thử tài ông thầy này xem sao.'\n\nCon muỗi bay đến đậu lên trán ông thầy. Ông thầy vẫn ngồi im. Con muỗi lại bay đến đậu lên mũi ông. Ông thầy vẫn không nhúc nhích. Cuối cùng, con muỗi đậu lên tai ông và cắn một cái thật đau.\n\nÔng thầy bỗng mở mắt ra, mỉm cười và nói: 'Biết rồi! Muỗi mà cũng đòi thử tài ta sao?'",
                        "Truyện cười dân gian"),
                new Story("Tại sao gà qua đường",
                        "Một sinh viên triết học hỏi thầy: 'Thưa thầy, tại sao con gà lại qua đường?'\n\nThầy trầm ngâm suy nghĩ một lúc rồi trả lời: 'Câu hỏi này thật sâu sắc. Con gà qua đường không phải để đến bên kia đường, mà để cho chúng ta hiểu rằng đôi khi trong cuộc sống, chúng ta cần phải vượt qua những rào cản để tìm thấy ý nghĩa thực sự của tồn tại.'\n\nSinh viên ngơ ngác: 'Nhưng thưa thầy, con nghĩ đơn giản là nó muốn sang bên kia đường thôi ạ.'",
                        "Truyện cười học đường"),
                new Story("Bố mẹ và toán học",
                        "Mẹ hỏi con: 'Con trai, nếu bố con cho con 10.000 đồng, mẹ cho con 10.000 đồng, thì con có bao nhiêu tiền?'\n\nĐứa con trả lời: '10.000 đồng ạ!'\n\nMẹ ngạc nhiên: 'Sao lại 10.000? 10.000 + 10.000 = 20.000 chứ!'\n\nĐứa con giải thích: 'Nhưng thực tế bố con chưa bao giờ cho con tiền nên con chỉ có 10.000 của mẹ thôi ạ!'",
                        "Truyện cười gia đình")
        );

        adapter = new StoryPagerAdapter(this, stories);
        viewPager.setAdapter(adapter);

        ivBack.setOnClickListener(v -> finish());
    }
}
package com.example.nguyenxuanhailab4th;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class M002StoryFrg extends Fragment {
    private Context mContext;
    private ArrayList<StoryEntity> listStory;
    private String topicName;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.m002_frg_story, container, false);
        initViews(rootView);
        return rootView;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }

    private void initViews(View v) {
        v.findViewById(R.id.iv_back).setVisibility(View.VISIBLE);
        v.findViewById(R.id.iv_back).setOnClickListener(v1 -> backToM001Screen());

        ((TextView) v.findViewById(R.id.tv_name)).setText(topicName);

        RecyclerView rv = v.findViewById(R.id.rv_story);
        ArrayList<StoryEntity> listStory = readStory();
        StoryAdapter adapter = new StoryAdapter(listStory, mContext);
        rv.setAdapter(adapter);
        rv.setLayoutManager(new LinearLayoutManager(mContext));
    }

    private ArrayList<StoryEntity> readStory() {
        ArrayList<StoryEntity> listStory = new ArrayList<>();

        listStory.add(new StoryEntity(topicName, "Đối tượng tình nghi", "Tôi vừa chuyển đến phòng kế toán được hai tháng nhưng do bản tính ít nói nên không hợp gu với các chị U40 trong phòng. Vì thế các chị cũng chả mặn mà, vui vẻ gì với tôi. Hôm đó phòng được đối tác mời đi chiêu đãi, vì đang làm dở việc, chưa kể không phải đối tượng buôn nên tôi không đi mà ở lại canh phòng. Khi mọi người đi ăn về, bỗng chị phó phòng kêu mất chiếc Iphone do hết pin nên để lại trong tủ đồ.\n" +
                "Tất cả ánh mắt đổ dồn vào tôi, vì cả buổi trưa chỉ có mình tôi ở lại. Tôi không biết phải thanh minh thế nào, tôi chỉ nói một cách đơn giản là mình không lấy. Nhưng chị đã mỉa mai: “Chả nhẽ nó tự mọc cánh bay mất. Đúng là tháng này thầy bảo mình có hạn mà”. Tôi đề nghị chị gọi bảo vệ để kiểm tra, tìm kiếm nhưng chị phẩy tay không cần: “Đã bị ăn cắp thì có tìm cũng chả thấy. Thôi thí của em ạ”.\n" +
                "Tôi biết chị đang móc họng mình mà không làm sao thanh minh được. Sau vụ đó tôi được sống trong không khí sưng sỉa, lạnh nhạt, mọi người trong phòng vốn đã chẳng mấy cảm tình với tôi nay lại càng tẩy chay ra mặt. Phải đến hơn một tháng sau, khi dọn hồ sơ giấy tờ thì chị phó phòng lại nhìn thấy chiếc điện thoại nằm lọt trong khe tủ.\n" +
                "Chị cầm lên nhìn tôi ngường ngượng, nhưng nhanh chóng thản nhiên như không: “Tự nhiên lại thấy, đúng là cái gì của mình thì rồi cũng quay về”. Tôi cũng nhẹ nhàng đáp: “Em nghĩ nó có cánh đấy chị ạ”. Chị lườm tôi đứt mắt nhưng cũng chả làm gì được. Sau vụ đó thì tôi biết thân biết phận, thực hiện bài ngoại giao khéo léo với các chị trong phòng chứ kéo dài tình trạng cấm vận thì chỉ có thiệt thân."));
        listStory.add(new StoryEntity(topicName, "Nịnh sếp thì phải nịnh cả đường đi lối về", "Em của chị trưởng phòng tôi vốn là sinh viên nhưng em có thêm nghề tay trái bán mĩ phẩm và đối tượng khách hàng chủ yếu dựa trên sự quen biết của bà chị. Em rất biết lựa thời điểm phù hợp khi cả phòng đang quây quần tán chuyện trong giờ nghỉ trưa thì xuất hiện. Trưởng phòng ở đó nên các chị ai cũng mở ví mua ủng hộ em đến giới thiệu sản phẩm. Tôi vốn bị dị ứng mỹ phẩm nên đành từ chối. Xong xuôi đâu đó sếp mới rời vị trí.\n" +
                "Thấy bở nên hàng tháng em lại lượn qua đôi lần xem các chị có nhu cầu gì thêm nữa không. Sau màn bán mỹ phẩm đắt hàng, em lại còn làm cộng tác viên bán bảo hiểm từ xe máy đến thân thể. Khỏi phải nói, chúng tôi xoay như chong chóng. Có hôm mấy chị em ngồi tán chuyện, bày tỏ bức xúc vụ em gái sếp “khéo” bán hàng quá. Đúng lúc tôi đang “lên án” thì sếp đi vào. Mặt sếp tuy không biến đổi nhưng tôi vẫn sợ thót tim.\n" +
                "Từ hôm đó, tôi thường xuyên bị mắng mỏ vì những lỗi hết sức nhỏ nhặt kiểu như: Đi ngân hàng về muộn thì “Cô ngủ ra đường đấy à?”. Nộp chậm bản quyết toán do máy in bị hỏng cũng bị mát mẻ. Giờ làm việc thì toàn chia cho tôi vào những ca oái oăm vì lý do tôi còn son rỗi nên phải đi lại, trực chiến giúp chị em có gia đình. Chưa kịp có phản ứng gì chống lệnh, tôi được điều sang chi nhánh mới của công ty, thoát khỏi tầm kiểm soát của bà chị. Ở lại vài tháng nữa chắc tôi không nhịn nổi mà xin chuyển việc mất."));
        listStory.add(new StoryEntity(topicName, "Mẹ của phi công", "Không hiểu có phải cao số hay không nhưng ba chục lá vàng rơi rồi mà tôi vẫn có mặt trong danh sách hội độc thân. Nhưng từ ngày có anh chàng chuyên viên IT mới chuyển về thì tôi bắt đầu bước vào tình trường. Trong công ty không biết bao hoa thơm quả ngọt vừa chín tới mời chào nhưng vẫn không lọt qua được vòng gửi xe của hắn trong khi tôi lại được tuyển thẳng. Chắc tại mốt “Phi công trẻ thích vượt chướng ngại vật” đang lên ngôi.\n" +
                "Thời gian đầu, tôi thẳng thừng từ chối vì tên nhóc ấy kém tôi đến tận 8 tuổi. Nhưng càng tránh càng bị hắn đeo với toàn chiêu độc. Chúng tôi thành một cặp trước bao ánh mắt dị nghị. Tôi lờ đi mọi lời chỉ trích hay khích bác đàm tiếu trong công ty để hưởng thụ chút hạnh phúc muộn màng.\n" +
                "Nhưng niềm vui đó không lâu, mẹ của người yêu tôi đã đến tận công ty làm loạn. Bà cầm một lọ thuốc ngủ xông thẳng vào phòng giám đốc đe dọa, bắt ông phải can thiệp. Bà ta vừa uy hiếp vừa xỉa xói vào mặt tôi những lời lẽ nghe buốt ruột. Người yêu tôi bên tình bên hiếu không thể chọn một nên đứng đực mặt ra và bị mẹ lôi về nhà. Lúc này tôi chợt nhận ra hoàng tử của mình vẫn chỉ là cậu nhóc không thể vượt qua cái bóng quá lớn của mẹ."));
        listStory.add(new StoryEntity(topicName, "Chiêu tăng công việc để không có than phiền", "John, chủ doanh nghiệp xuất khẩu thủy sản, nổi tiếng khó tính và keo kiệt, nhận ra nhân viên bận rộn đến mức không còn thời gian để thở. Người bạn gợi ý:\n" +
                "“Nhân viên than phiền nhiều đấy”.\n" +
                "John suy nghĩ:\n" +
                "“Có lẽ tôi cần phải thay đổi một chút!”.\n" +
                "Người bạn tán thành:\n" +
                "“Đúng vậy! Khi sai, cần phải sửa!”\n" +
                "John quyết định:\n" +
                "“Vâng, tôi sẽ điều chỉnh công việc để họ có thời gian than phiền”."));
        listStory.add(new StoryEntity(topicName, "Ly cà phê", "Một người thư ký nọ chịu trách nhiệm mang cà phê đến cho một ông quan toà vào mỗi buổi sáng. Nhưng vị quan toà rất tức giận khi thấy ly cà phê lúc nào cũng chỉ còn có 2/3. Người thư ký giải thích là vì anh phải gấp rút mang cà phê đến khi nó còn nóng nên bị đổ ra trên đường đi.\n" +
                "\n" +
                "Mặc cho ông quan toà la mắng hay phàn nàn như thế nào, anh thư ký cũng ko bao giờ mang đến một ly cà phê đầy. Quá bực mình, ông quan tòa dự định giảm 1/3 tiền lương của anh thư ký nếu anh ko làm hài lòng ông. Vậy là từ đó về sau, lúc nào một ly cà phê đầy cũng được đặt trước mặt ông quan tòa mỗi buổi sáng.\n" +
                "\n" +
                "Ông quan tòa rất đắc chí về sự thành công của mình và đồng thời cũng rất thắc mắc anh thư ký đã dùng cách nào để làm được như vậy.\n" +
                "\n" +
                "“Cũng đâu có gì nhiều lắm đâu, tôi chỉ ngậm 1 ngụm trong phòng pha cà phê và nhả ra trước cửa văn phòng của ông thôi”."));

        return listStory;
    }
    public void setTopicName(String topicName){
        this.topicName = topicName;
    }
    private void backToM001Screen() {
        ((MainActivity) getActivity()).backToM001Screen();
    }
}
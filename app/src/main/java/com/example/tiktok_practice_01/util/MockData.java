package com.example.tiktok_practice_01.util;

import com.example.tiktok_practice_01.model.ExperienceCard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class MockData {
    // 总模拟数据量配置
    private static final int TOTAL_MOCK_DATA_COUNT = 100;
    // 默认页面大小
    private static final int DEFAULT_PAGE_SIZE = 4;
    private static final String[] TITLES = new String[]{
            "天菩萨...他的面相真的应了老人那句话",
            "有人需要帮忙创建账号吗",
            "#每日分享 #失眠",
            "嗨，这里是三岁的我，和我80年代的家庭 #几年",
            "动物园",
            "旅行的意义到底是什么？",
            "瑞幸咖啡有优惠券啦！",
            "海底世界真漂亮"
    };
    private static final String[] USERNAMES = new String[]{
            "麦克阿瑟", "Wuti", "林公子", "小不点", "动物管家", "旅行家", "咖啡迷", "海洋爱好者"
    };
    private static final String[] IMAGE_URLS = {
            "https://p1.ssl.img.360kuai.com/t015933ecdfc9cc71f6.jpg",
            "https://lcloud.longene.com.cn/upload/image/20190731/1564549020284064549.png",
            "https://ts2.tc.mm.bing.net/th/id/OIP-C.Itw9rj3u3QtyghhA_hP_9AHaF4?rs=1&pid=ImgDetMain&o=7&rm=3",
            "https://5b0988e595225.cdn.sohucs.com/images/20190624/f528f17255ec4f0f8b5135d9c595cfe9.jpeg",
            "https://ts3.tc.mm.bing.net/th/id/OIP-C.DdIYnwGZTWAnJTxxSero-AHaFv?rs=1&pid=ImgDetMain&o=7&rm=3",
            "https://ts2.tc.mm.bing.net/th/id/OIP-C.MOpLNQJQn6ohcVAC777DOgHaE8?rs=1&pid=ImgDetMain&o=7&rm=3",
            "https://image.yunkuaimai.com/Public/Uploads/Images/temp/admin_149/2019-08-31/5d6a19de469a9.jpg",
            "https://img.pconline.com.cn/images/upload/upc/tx/photoblog/1812/17/c11/124186034_1545058523843.jpg"
    };
    private static final String[] AVATAR_URLS = {
            "https://img.ixintu.com/download/jpg/202110/68075ed9a74c7a605609e05a3069ccdb_610_1001.jpg!ys",
            "https://c-ssl.dtstatic.com/uploads/blog/202301/24/20230124103727_88953.thumb.400_0.jpg",
            "https://www.keaitupian.cn/cjpic/frombd/0/253/1528841472/3312730720.jpg",
            "https://c-ssl.dtstatic.com/uploads/blog/202207/13/20220713171047_d59a3.thumb.400_0.jpeg",
            "https://www.keaitupian.cn/cjpic/frombd/0/253/1017600134/1311902018.jpg",
            "https://c-ssl.dtstatic.com/uploads/blog/202207/14/20220714011051_ca661.thumb.400_0.jpg",
            "https://pic.qqans.com/up/2024-3/17102034272791837.jpg",
            "https://ts4.tc.mm.bing.net/th/id/OIP-C.MoF1-mWdoyjOkCI0gYH9uAAAAA?rs=1&pid=ImgDetMain&o=7&rm=3"
    };
    private static final Random random = new Random();

    // 生成指定页码的Mock数据
    public static List<ExperienceCard> generateData(int page) {
        List<ExperienceCard> data = new ArrayList<>();
        int pageSize = 4;
        int startId = (page - 1) * pageSize;

        if(startId >= TOTAL_MOCK_DATA_COUNT) {
            return Collections.emptyList(); // 超出总数据量，返回空列表
        }

        // 计算本页应该生成多少条数据
        int endId = Math.min(startId + pageSize, TOTAL_MOCK_DATA_COUNT);

        for (int id = startId; id < endId; id++) {
            // 通过取模运算 (%) 实现资源的动态（循环）利用
            int resourceIndex = id % TITLES.length;
            int imageIndex = id % IMAGE_URLS.length;
            int avatarIndex = id % AVATAR_URLS.length;

            // 动态生成点赞数 (范围 10-99)
            int likeCount = random.nextInt(99) + 10;
            // 随机设置是否已点赞
            boolean isLiked = random.nextBoolean();

            data.add(new ExperienceCard(
                    id + 1, // 将 ID 从 1 开始编号
                    IMAGE_URLS[imageIndex],
                    TITLES[resourceIndex],
                    AVATAR_URLS[avatarIndex],
                    USERNAMES[resourceIndex],
                    likeCount,
                    isLiked
            ));
        }
        return data;
    }

}


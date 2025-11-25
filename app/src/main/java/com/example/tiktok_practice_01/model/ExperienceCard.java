package com.example.tiktok_practice_01.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExperienceCard {
    private int id;                // 卡片ID
    private String imageUrl;       // 图片URL
    private String title;          // 标题
    private String avatarUrl;      // 用户头像URL
    private String username;       // 用户名
    private int likeCount;         // 点赞数
    private boolean isLiked;       // 是否已点赞
}

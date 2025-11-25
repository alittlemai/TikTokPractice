package com.example.tiktok_practice_01.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.tiktok_practice_01.R;
import com.example.tiktok_practice_01.model.ExperienceCard;

import java.util.List;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class ExperienceAdapter extends RecyclerView.Adapter<ExperienceAdapter.ViewHolder> {

    private final Context context;
    private final List<ExperienceCard> experienceCards;
    private final LikeClickListener likeClickListener;

    //内部ViewHolder
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivCardImage, ivAvatar, ivLike;
        TextView tvTitle, tvUsername, tvLikeCount;
        public ViewHolder(@NonNull View view) {
            super(view);
            ivCardImage = view.findViewById(R.id.iv_experience_card_image);
            tvTitle = view.findViewById(R.id.tv_experience_title);
            ivAvatar = view.findViewById(R.id.iv_user_avatar);
            tvUsername = view.findViewById(R.id.tv_username);
            ivLike = view.findViewById(R.id.iv_like_icon);
            tvLikeCount = view.findViewById(R.id.tv_like_count);
        }
    }

    //点赞监听器
    public interface LikeClickListener {
        void LikeClick(int position);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.experience_card, parent, false);
        return new ViewHolder(view);
    }

    // 绑定卡片数据到视图
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ExperienceCard experienceCard = experienceCards.get(position);
        //加载图片资源
        Glide.with(context)
                .load(experienceCard.getImageUrl())
                .placeholder(R.drawable.ic_placeholder)
                .error(R.drawable.ic_error)
                .into(holder.ivCardImage);
        Glide.with(context)
                .load(experienceCard.getAvatarUrl())
                .placeholder(R.drawable.ic_placeholder)
                .error(R.drawable.ic_error)
                .circleCrop()
                .into(holder.ivAvatar);
        //绑定数据
        holder.tvTitle.setText(experienceCard.getTitle());
        holder.tvUsername.setText(experienceCard.getUsername());
        holder.tvLikeCount.setText(String.valueOf(experienceCard.getLikeCount()));
        if(experienceCard.isLiked()) {
            holder.ivLike.setImageResource(R.drawable.ic_like_icon);
        } else {
            holder.ivLike.setImageResource(R.drawable.ic_unlike_icon);
        }
        //设置点赞点击事件
        holder.ivLike.setOnClickListener(v -> {
            likeClickListener.LikeClick(position);
        });
    }

    @Override
    public int getItemCount() {
        return experienceCards.size();
    }

}

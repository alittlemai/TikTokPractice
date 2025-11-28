package com.example.tiktok_practice_01;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.tiktok_practice_01.adapter.ExperienceAdapter;
import com.example.tiktok_practice_01.model.ExperienceCard;
import com.example.tiktok_practice_01.util.MockData;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements ExperienceAdapter.LikeClickListener{
    private RecyclerView recyclerView; //瀑布流
    private SwipeRefreshLayout swipeRefresh; //下拉刷新
    private Button btnSwitchLayout; //切换布局按钮
    private List<ExperienceCard> experienceCards; //数据列表
    private ExperienceAdapter experienceAdapter; //适配器
    private StaggeredGridLayoutManager layoutManager; //布局管理器
    private boolean isLoading = false; //加载状态
    private int currentPage = 1; //当前页码
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        // 初始化视图
        initViews();
        // 配置瀑布流
        setupRecyclerView();
        // 配置下拉刷新
        setupSwipeRefresh();
        // 配置布局切换
        setupLayoutSwitch();
        // 加载初始数据
        loadInitialData();
    }
    private void initViews() {
        // 初始化视图控件的代码，瀑布流、下拉刷新、布局切换按钮
        recyclerView = findViewById(R.id.recycler_view);
        swipeRefresh = findViewById(R.id.swipe_refresh);
        btnSwitchLayout = findViewById(R.id.btn_switch_layout);
    }
    // 配置瀑布流布局和上拉加载
    private void setupRecyclerView() {
        experienceCards = new ArrayList<>(); // 初始化数据列表
        experienceAdapter = new ExperienceAdapter(this, experienceCards, this);
        //瀑布流布局
        layoutManager = new StaggeredGridLayoutManager(
                2, StaggeredGridLayoutManager.VERTICAL); //两列，垂直排列
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(experienceAdapter);
        //上拉加载监听器
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if(dy <= 0) return; //只处理向下滚动

                int[] lastVisibleItemPositions = layoutManager.findLastVisibleItemPositions(null);
                int maxPosition = getMax(lastVisibleItemPositions);
                if(!isLoading && maxPosition >= experienceAdapter.getItemCount() - 4) {
                    //加载更多数据
                    loadMoreData();
                }
            }
        });
    }
    private int getMax(int[] lastVisibleItemPositions) {
        int max = lastVisibleItemPositions[0];
        for(int value : lastVisibleItemPositions) {
            if(value > max) {
                max = value;
            }
        }
        return max;
    }
    private void loadMoreData() {
        isLoading = true;
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // 异步加载逻辑开始
            List<ExperienceCard> newData = MockData.generateData(currentPage + 1); // 预取下一页数据
            if (newData.isEmpty()){ // 无更多数据
                Toast.makeText(this, "无更多数据", Toast.LENGTH_SHORT).show();
                isLoading = false;
                return;
            }
            // 数据有效，更新页码和列表
            currentPage++;
            int startPosition = experienceCards.size();
            experienceCards.addAll(newData);
            experienceAdapter.notifyItemRangeInserted(startPosition, newData.size());
            // 异步加载完成
            isLoading = false;
        }, 1000); // 模拟网络延迟
    }
    // 配置下拉刷新功能
    private void setupSwipeRefresh() {
        swipeRefresh.setOnRefreshListener(() -> {
            //模拟刷新数据
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                experienceCards.clear();
                currentPage = 1;
                List<ExperienceCard> newData1 = MockData.generateData(currentPage);
                List<ExperienceCard> newData2 = MockData.generateData(++currentPage);
                experienceCards.addAll(newData1);
                experienceCards.addAll(newData2);
                experienceAdapter.notifyDataSetChanged();
                swipeRefresh.setRefreshing(false); //停止刷新动画
                Toast.makeText(this, "刷新成功", Toast.LENGTH_SHORT).show();
            }, 1000); //模拟网络延迟
        });
    }
    // 加载初始数据
    private void loadInitialData() {
        //加载前两页数据
        experienceCards.addAll(MockData.generateData(currentPage));
        experienceCards.addAll(MockData.generateData(currentPage + 1));
        experienceAdapter.notifyDataSetChanged();
    }
    // 配置布局切换按钮
    private void setupLayoutSwitch() {
        btnSwitchLayout.setOnClickListener(v -> {
            if (layoutManager.getSpanCount() == 2) {
                layoutManager.setSpanCount(1); //当前为双列，切换到单列
                btnSwitchLayout.setText("切换到双列布局"); //按钮文字
            } else {
                layoutManager.setSpanCount(2);
                btnSwitchLayout.setText("切换到单列布局");
            }
            layoutManager.requestLayout(); //请求布局更新
            experienceAdapter.notifyItemRangeChanged(0, experienceAdapter.getItemCount());
        });
    }
    // 点赞事件监听
    @Override
    public void LikeClick(int position) {
        ExperienceCard card = experienceCards.get(position);
        card.setLiked(!card.isLiked());
        card.setLikeCount(card.isLiked() ? card.getLikeCount() + 1 : card.getLikeCount() - 1);
        experienceAdapter.notifyItemChanged(position);
    }
}
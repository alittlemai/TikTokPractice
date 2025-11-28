# 抖音经验频道

## 项目简介

抖音经验频道是一款仿抖音风格的经验分享应用，采用瀑布流布局展示各类经验分享卡片。用户可以浏览不同的经验内容，点赞喜欢的内容，并支持下拉刷新和上拉加载更多功能。

## 功能特点

### 1. 瀑布流展示
- 使用 RecyclerView 配合 StaggeredGridLayoutManager 实现双列瀑布流布局
- 支持单列/双列布局切换功能

### 2. 交互功能
- **点赞功能**：点击卡片下方的爱心图标可对内容进行点赞/取消点赞操作
- **下拉刷新**：使用 SwipeRefreshLayout 实现下拉刷新，获取最新数据
- **上拉加载**：滚动到底部时自动加载更多内容
- **布局切换**：提供按钮可在单列和双列布局间切换

### 3. 数据展示
- 展示经验卡片，包含：
  - 经验图片
  - 经验标题
  - 用户头像
  - 用户名
  - 点赞数及点赞状态

## 技术实现

### 主要技术栈
- **开发语言**：Java
- **界面框架**：Android SDK
- **图片加载**：Glide
- **第三方库**：
  - Lombok（简化Java代码）
  - CardView（卡片式UI设计）
  - RecyclerView（高效列表展示）
  - SwipeRefreshLayout（下拉刷新）

### 核心组件

#### 1. MainActivity
应用主界面，负责：
- 初始化界面元素
- 配置 RecyclerView 瀑布流布局
- 实现下拉刷新功能
- 处理上拉加载更多逻辑
- 管理布局切换功能
- 处理点赞事件

#### 2. ExperienceAdapter
RecyclerView 的适配器，负责：
- 绑定经验卡片数据到视图
- 使用 Glide 加载图片资源
- 处理点赞点击事件

#### 3. ExperienceCard
数据模型类，包含以下属性：
- id：卡片唯一标识
- imageUrl：经验图片链接
- title：经验标题
- avatarUrl：用户头像链接
- username：用户名
- likeCount：点赞数量
- isLiked：是否已点赞状态

#### 4. MockData
模拟数据生成工具类，用于：
- 生成测试用的经验卡片数据
- 提供分页数据加载功能

## 项目结构

```
app/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/tiktok_practice_01/
│   │   │       ├── adapter/           # 适配器
│   │   │       ├── model/             # 数据模型
│   │   │       ├── util/              # 工具类
│   │   │       └── MainActivity.java  # 主界面
│   │   └── res/                       # 资源文件
│   │       ├── layout/                # 布局文件
│   │       └── drawable/              # 图片资源
│   └── build.gradle.kts               # 构建配置
└── ...
```

## 运行环境

- 最低支持 Android 7.0 (API Level 24)
- 开发工具：Android Studio
- 构建工具：Gradle

## 权限声明

应用需要以下权限：
- INTERNET：用于加载网络图片资源

## 使用说明

1. 应用启动后会自动加载初始数据并以瀑布流形式展示
2. 点击卡片下方的爱心图标可进行点赞/取消点赞操作
3. 下拉屏幕可刷新数据
4. 上拉滚动到底部可加载更多内容
5. 点击"切换双列/单列"按钮可在不同布局间切换


## 项目截图

应用主界面展示效果：

![应用截图](screenshots/app_screenshot.png)


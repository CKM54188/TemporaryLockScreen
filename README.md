# 临时锁屏（娱乐模拟版）

这是一个普通 Android 应用：启动后显示仿 Android 风格的全屏娱乐锁定页面，倒计时 5 分钟后自动关闭。

## 功能
- 全屏仿系统锁定画面和 05:00 倒计时。
- 尝试隐藏状态栏和导航栏；系统手势仍可退出。
- 5 分钟后自动解除。
- 长按「紧急退出」3 秒可提前退出。
- 不申请 Root、设备管理员或无障碍权限，不会真正接管系统，也不会阻止关机、强制停止或切换到系统界面。

## 获取可安装 APK（无需本机安装 Android Studio）
1. 登录 GitHub 并新建一个空仓库。
2. 将本项目 ZIP 解压，把里面所有文件上传到仓库根目录（包括 `.github` 隐藏目录）。
3. 打开仓库的 **Actions** 页面，选择 **Build installable Android APK**，点击 **Run workflow**。
4. 构建完成后进入该次运行记录，在 **Artifacts** 下载 `temporary-lockscreen-debug-apk`。
5. 解压后得到 `app-debug.apk`，传到 Android 手机上安装。系统可能会提示允许从该来源安装应用。

## 本地构建
使用 Android Studio 打开项目，等待 Gradle 同步，然后选择 Build > Build Bundle(s) / APK(s) > Build APK(s)。

## 说明
该 APK 使用 Android debug 签名，适合个人测试和侧载安装。若要发布到应用商店，需要使用自己的正式签名密钥重新构建。不同 Android 厂商对沉浸式全屏的处理可能不同；系统导航、紧急呼叫、关机等系统级操作始终由 Android 控制。

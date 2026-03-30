SplashActivity 

####### Trước khi chạy nhớ đổi name trong AndroidManifest thành SplashActivity #######

Mô tả: 
Màn hình khởi động (Splash Screen) của ứng dụng CáuPhim, hiển thị logo, tagline và loading indicator trước khi chuyển sang màn hình chính.

Layout (activity_splash.xml)
Cấu trúc giao diện:

Nền đen toàn màn hình
Logo app gồm 2 TextView ghép ngang:

"Cáu" — màu cam #FF8C00, 45sp, bold
"Phim" — màu trắng #FFFFFF, 45sp, bold


Tagline (tvTagline) — xuất hiện bằng hiệu ứng fade-in sau logo
ProgressBar (progressBar) — indeterminate, màu cam, xuất hiện ở cuối màn hình


Strings cần khai báo (strings.xml)
xml<string name="title1">Cáu</string>
<string name="title2">Phim</string>
<string name="title3">Tagline của app...</string>

Logic cần implement trong SplashActivity.kt
kotlin
// 1. Hiệu ứng xuất hiện cho logo (llAppName)
// 2. Fade-in cho tvTagline sau logo
// 3. Fade-in cho progressBar
// 4. Sau N giây → chuyển sang MainActivity
Các bước animation gợi ý:
    Logo xuất hiện ngay hoặc scale/fade-in
    Tagline fade-in sau ~500ms
    ProgressBar fade-in sau ~800ms
    Delay ~2–3 giây rồi startActivity(MainActivity) + finish()

Dependencies
Không cần thư viện ngoài — dùng ViewPropertyAnimator hoặc ObjectAnimator có sẵn trong Android SDK.

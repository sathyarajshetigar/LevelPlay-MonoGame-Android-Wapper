# MonoGame LevelPlay Wrapper
-keep class com.monogame.levelplay.** { *; }
-keep interface com.monogame.levelplay.** { *; }

# LevelPlay SDK (included in SDK docs)
-keepclassmembers class * implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator *;
}
-keep class com.ironsource.** { *; }
-dontwarn com.ironsource.**

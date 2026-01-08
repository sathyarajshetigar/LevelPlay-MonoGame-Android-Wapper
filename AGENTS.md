# AGENTS.md - MonoGame.LevelPlay.Android

**Project**: C# wrapper for Unity LevelPlay ads SDK in MonoGame Android games  
**Status**: Greenfield (PRD complete, implementation pending)  
**Architecture**: Thin Java Wrapper + .NET Android Binding Library

---

## OVERVIEW

Bridges LevelPlay Android SDK (Java/Kotlin) to MonoGame via:
1. `levelplay-wrapper.aar` - Java facade simplifying SDK surface
2. `LevelPlayWrapper.Android.Binding` - Auto-generated C# bindings
3. `MonoGame.LevelPlay.Android` - Idiomatic C# API with thread marshalling

---

## PROJECT STRUCTURE (TARGET)

```
MonoGame.LevelPlay/
├── src/
│   ├── native/levelplay-wrapper/      # Java wrapper (Gradle)
│   │   └── src/main/java/com/monogame/levelplay/
│   │       ├── LevelPlayBridge.java   # Main entry
│   │       ├── RewardedAdWrapper.java
│   │       ├── InterstitialAdWrapper.java
│   │       ├── BannerAdWrapper.java
│   │       └── listeners/             # Callback interfaces
│   │
│   ├── LevelPlayWrapper.Android.Binding/  # .NET Android Binding
│   │   ├── *.csproj
│   │   └── Transforms/Metadata.xml
│   │
│   └── MonoGame.LevelPlay.Android/    # C# wrapper library
│       ├── Ads/                       # IRewardedAd, IBannerAd, etc.
│       ├── Listeners/                 # C# listener interfaces
│       ├── Models/                    # LevelPlayAdInfo, LevelPlayError
│       └── Factory/                   # LevelPlayAdsFactory
│
├── samples/                           # Sample MonoGame project
└── docs/
```

---

## BUILD COMMANDS

### Java Wrapper (Gradle)
```bash
cd src/native/levelplay-wrapper
./gradlew assembleRelease
# Output: build/outputs/aar/levelplay-wrapper-release.aar
```

### .NET Projects
```bash
dotnet restore MonoGame.LevelPlay.sln
dotnet build MonoGame.LevelPlay.sln -c Release

# Run tests
dotnet test
dotnet test --filter "FullyQualifiedName~RewardedAd"  # Single test class
dotnet test --filter "MethodName=TestAdLoad"          # Single test method

# Pack NuGet
dotnet pack -c Release -o ./artifacts
```

---

## CODE STYLE

### C# Conventions
- **Framework**: net7.0-android or net8.0-android
- **Nullable**: Enable, **Implicit usings**: Enable, **File-scoped namespaces**: Yes
- **Naming**: Interfaces `I` prefix, private fields `_camelCase`, properties `PascalCase`
- **Async**: Callbacks over async/await (SDK is callback-based)

### Java Conventions
- **Min SDK**: 21, **Target SDK**: 34
- **Language**: Java 8+ (no Kotlin - simpler binding)
- **Package**: `com.monogame.levelplay`

---

## INTERFACE DESIGN RULES

### Listener Pattern (MANDATORY)
```csharp
// CORRECT: Interface-based listeners
public interface IRewardedAdListener
{
    void OnAdLoaded(LevelPlayAdInfo adInfo);
    void OnAdLoadFailed(LevelPlayAdError error);
    void OnAdRewarded(LevelPlayReward reward, LevelPlayAdInfo adInfo);
}

// WRONG: Event-based
public event EventHandler<AdLoadedEventArgs> AdLoaded;  // NO
```

### Thread Marshalling (CRITICAL)
```csharp
// ALL callbacks MUST fire on main thread
private void InvokeOnMainThread(Action action)
{
    _syncContext?.Post(_ => action(), null) ?? action();
}
```

### Factory Pattern
```csharp
// CORRECT: Use factory
var rewardedAd = LevelPlayAdsFactory.CreateRewardedAd("adUnitId");

// WRONG: Direct instantiation
var rewardedAd = new RewardedAd("adUnitId");  // NO
```

---

## ANTI-PATTERNS

### NEVER DO
- Suppress warnings with `#pragma warning disable`
- Empty catch blocks: `catch (Exception) { }`
- Block main thread with `.Result` or `.Wait()`
- Fire callbacks on background thread
- Expose internal Java binding types in public API
- Use MAUI dependencies (pure Xamarin.Android only)

### BINDING LIBRARY RULES
- NEVER modify auto-generated C# in Binding project
- Use `Transforms/Metadata.xml` for fixes
- Use `Additions/` folder for manual extensions

---

## JAVA WRAPPER RULES

```java
// ALWAYS forward callbacks on main thread with null check
public void onAdLoaded(LevelPlayAdInfo info) {
    mainHandler.post(() -> {
        if (listener != null) listener.onAdLoaded(convertAdInfo(info));
    });
}

// ALWAYS call SDK lifecycle methods
@Override protected void onResume() { super.onResume(); IronSource.onResume(this); }
@Override protected void onPause() { super.onPause(); IronSource.onPause(this); }
```

---

## DEPENDENCIES

### LevelPlay SDK (Gradle)
```gradle
implementation 'com.unity3d.ads-mediation:mediation-sdk:9.2.0'
implementation 'com.google.android.gms:play-services-appset:16.0.0'
implementation 'com.google.android.gms:play-services-ads-identifier:18.1.0'
```

---

## AD FORMATS

| Format | Class | Listener | Notes |
|--------|-------|----------|-------|
| Rewarded | `IRewardedAd` | `IRewardedAdListener` | Full-screen, user-initiated |
| Interstitial | `IInterstitialAd` | `IInterstitialAdListener` | Full-screen, system-initiated |
| Banner | `IBannerAd` | `IBannerAdListener` | 320x50, 728x90, 300x250 |

Native Ads: **NOT SUPPORTED** (out of scope)

---

## MEDIATION ADAPTERS

Separate NuGet packages - install only what's needed:
- `MonoGame.LevelPlay.Adapter.AdMob`
- `MonoGame.LevelPlay.Adapter.AppLovin`
- `MonoGame.LevelPlay.Adapter.Meta`
- `MonoGame.LevelPlay.Adapter.UnityAds`

---

## TESTING

```bash
# Unit tests
dotnet test tests/MonoGame.LevelPlay.Android.Tests/

# Manual testing - enable LevelPlay test suite
IronSource.setMetaData("is_test_suite", "enable");
IronSource.launchTestSuite(context);
```

---

## COMMON GOTCHAS

1. **Binding generation fails**: Check `Transforms/Metadata.xml` for type conflicts
2. **Callbacks not firing**: Ensure main thread dispatch is working
3. **ProGuard strips classes**: Add keep rules for `com.monogame.levelplay.**`
4. **Kotlin version mismatch**: LevelPlay requires Kotlin 1.7.0+
5. **Missing Google Play Services**: Required for GAID

---

## REFERENCE DOCS

- [PRD.md](./PRD.md) - Full requirements and API design
- [LevelPlay Android SDK](https://developers.is.com/ironsource-mobile/android/android-sdk/)
- [.NET Android Binding](https://learn.microsoft.com/en-us/dotnet/android/binding-libs/)

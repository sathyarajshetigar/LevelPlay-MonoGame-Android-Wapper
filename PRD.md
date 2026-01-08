# PRD: MonoGame LevelPlay Android Wrapper

## Product Information Requirements Document

**Project Name:** MonoGame.LevelPlay.Android  
**Version:** 1.0.0  
**Date:** January 8, 2026  
**Author:** Development Team  

---

## 1. Executive Summary

### 1.1 Purpose
Create a C# wrapper library that enables MonoGame Android games to integrate Unity LevelPlay (ironSource) advertising SDK. The wrapper will bridge the gap between MonoGame's .NET Android environment and LevelPlay's native Android Java/Kotlin SDK.

### 1.2 Problem Statement
- Unity LevelPlay SDK provides native Android (Java/Kotlin) support
- MonoGame Framework has no official LevelPlay integration
- Game developers using MonoGame cannot monetize their Android games with LevelPlay ads
- No existing solution exists for this specific use case

### 1.3 Solution Overview
Build a **thin Java wrapper library** combined with a **.NET Android Binding Library** that:
1. Wraps LevelPlay Android SDK in a simplified Java facade
2. Generates C# bindings automatically via Xamarin/Android binding
3. Provides a clean, idiomatic C# API for MonoGame developers
4. Handles main thread marshalling for callbacks automatically

---

## 2. Architecture Decision

### 2.1 Approach Selection

After analyzing three potential approaches, **Option C: Thin Java Wrapper + Android Binding Library** is selected.

| Approach | Description | Pros | Cons |
|----------|-------------|------|------|
| **A. Pure Android Binding** | Direct binding of LevelPlay AAR | Minimal wrapper code | Complex API surface, difficult callback handling, potential binding issues with large SDK |
| **B. MAUI NativeLibraryInterop** | Use Community Toolkit pattern | Structured approach, good tooling | Designed for MAUI, not vanilla Xamarin.Android; adds unnecessary complexity |
| **C. Thin Java Wrapper + Binding** | Custom Java facade + binding | Full control, simplified API, easier callback handling, MonoGame-friendly | More initial work |

### 2.2 Why Option C?

1. **Simplified API Surface**: LevelPlay SDK is large with many classes. A Java wrapper exposes only what's needed.
2. **Callback Control**: Java wrapper can manage listener interfaces, making C# binding cleaner.
3. **Thread Safety**: Wrapper can ensure all callbacks fire on main thread before reaching C#.
4. **Future-Proof**: Decoupled from MAUI evolution; works with any .NET Android project.
5. **Adapter Flexibility**: Clean abstraction for adding/removing mediation adapters.
6. **No Dependency Issues**: Pure Xamarin.Android/.NET Android binding with no MAUI dependencies.

### 2.3 Architecture Diagram

```
┌─────────────────────────────────────────────────────────────────────────┐
│                         MonoGame Android Game                           │
│                           (C# Game Code)                                │
└─────────────────────────────────────────────────────────────────────────┘
                                    │
                                    ▼
┌─────────────────────────────────────────────────────────────────────────┐
│                    MonoGame.LevelPlay.Android                           │
│                      (C# Wrapper Library)                               │
│  ┌─────────────────┐ ┌──────────────────┐ ┌──────────────────────────┐ │
│  │ ILevelPlayAds   │ │ IRewardedAdListener│ │ Thread Marshalling      │ │
│  │ IRewardedAd     │ │ IInterstitialListener│ │ (SynchronizationContext)│ │
│  │ IInterstitialAd │ │ IBannerAdListener  │ │                          │ │
│  │ IBannerAd       │ │ IInitListener      │ │                          │ │
│  └─────────────────┘ └──────────────────┘ └──────────────────────────┘ │
└─────────────────────────────────────────────────────────────────────────┘
                                    │
                                    ▼
┌─────────────────────────────────────────────────────────────────────────┐
│              LevelPlayWrapper.Android.Binding                           │
│                  (Android Binding Library)                              │
│            Auto-generated C# bindings from Java AAR                     │
└─────────────────────────────────────────────────────────────────────────┘
                                    │
                                    ▼
┌─────────────────────────────────────────────────────────────────────────┐
│                   levelplay-wrapper.aar                                 │
│                    (Native Java Library)                                │
│  ┌─────────────────────────────────────────────────────────────────┐   │
│  │ LevelPlayBridge.java          - Main entry point                │   │
│  │ RewardedAdWrapper.java        - Rewarded ad facade              │   │
│  │ InterstitialAdWrapper.java    - Interstitial ad facade          │   │
│  │ BannerAdWrapper.java          - Banner ad facade                │   │
│  │ CallbackInterfaces.java       - Simplified callback interfaces  │   │
│  │ ThreadUtils.java              - Main thread enforcement         │   │
│  └─────────────────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────────────────┘
                                    │
                                    ▼
┌─────────────────────────────────────────────────────────────────────────┐
│                    LevelPlay Android SDK                                │
│                 (com.unity3d.ads-mediation:mediation-sdk)               │
│                          + Mediation Adapters                           │
└─────────────────────────────────────────────────────────────────────────┘
```

---

## 3. Functional Requirements

### 3.1 SDK Initialization

| Requirement ID | Description | Priority |
|----------------|-------------|----------|
| FR-INIT-001 | Initialize LevelPlay SDK with App Key | Must Have |
| FR-INIT-002 | Support optional User ID for server-to-server callbacks | Must Have |
| FR-INIT-003 | Provide initialization success callback | Must Have |
| FR-INIT-004 | Provide initialization failure callback with error details | Must Have |
| FR-INIT-005 | Support test mode configuration | Should Have |

### 3.2 Rewarded Ads

| Requirement ID | Description | Priority |
|----------------|-------------|----------|
| FR-RWD-001 | Create rewarded ad instance with Ad Unit ID | Must Have |
| FR-RWD-002 | Load rewarded ad | Must Have |
| FR-RWD-003 | Check if rewarded ad is ready | Must Have |
| FR-RWD-004 | Show rewarded ad | Must Have |
| FR-RWD-005 | Show rewarded ad with placement name | Must Have |
| FR-RWD-006 | Check if placement is capped | Should Have |
| FR-RWD-007 | Callback: OnAdLoaded with ad info | Must Have |
| FR-RWD-008 | Callback: OnAdLoadFailed with error | Must Have |
| FR-RWD-009 | Callback: OnAdDisplayed | Must Have |
| FR-RWD-010 | Callback: OnAdDisplayFailed with error | Must Have |
| FR-RWD-011 | Callback: OnAdClosed | Must Have |
| FR-RWD-012 | Callback: OnAdClicked | Should Have |
| FR-RWD-013 | Callback: OnAdRewarded with reward info (name, amount) | Must Have |
| FR-RWD-014 | Callback: OnAdInfoChanged (for higher CPM) | Nice to Have |

### 3.3 Interstitial Ads

| Requirement ID | Description | Priority |
|----------------|-------------|----------|
| FR-INT-001 | Create interstitial ad instance with Ad Unit ID | Must Have |
| FR-INT-002 | Load interstitial ad | Must Have |
| FR-INT-003 | Check if interstitial ad is ready | Must Have |
| FR-INT-004 | Show interstitial ad | Must Have |
| FR-INT-005 | Show interstitial ad with placement name | Must Have |
| FR-INT-006 | Check if placement is capped | Should Have |
| FR-INT-007 | Callback: OnAdLoaded with ad info | Must Have |
| FR-INT-008 | Callback: OnAdLoadFailed with error | Must Have |
| FR-INT-009 | Callback: OnAdDisplayed | Must Have |
| FR-INT-010 | Callback: OnAdDisplayFailed with error | Must Have |
| FR-INT-011 | Callback: OnAdClosed | Must Have |
| FR-INT-012 | Callback: OnAdClicked | Should Have |
| FR-INT-013 | Callback: OnAdInfoChanged | Nice to Have |

### 3.4 Banner Ads

| Requirement ID | Description | Priority |
|----------------|-------------|----------|
| FR-BAN-001 | Create banner ad instance with Ad Unit ID | Must Have |
| FR-BAN-002 | Support banner sizes: BANNER (320x50), LARGE (728x90), MREC (300x250) | Must Have |
| FR-BAN-003 | Support adaptive banner size | Should Have |
| FR-BAN-004 | Load banner ad | Must Have |
| FR-BAN-005 | Get banner view for display | Must Have |
| FR-BAN-006 | Set placement name | Should Have |
| FR-BAN-007 | Pause auto-refresh | Should Have |
| FR-BAN-008 | Resume auto-refresh | Should Have |
| FR-BAN-009 | Destroy banner | Must Have |
| FR-BAN-010 | Callback: OnAdLoaded with ad info | Must Have |
| FR-BAN-011 | Callback: OnAdLoadFailed with error | Must Have |
| FR-BAN-012 | Callback: OnAdDisplayed | Must Have |
| FR-BAN-013 | Callback: OnAdDisplayFailed with error | Should Have |
| FR-BAN-014 | Callback: OnAdClicked | Should Have |
| FR-BAN-015 | Callback: OnAdExpanded | Nice to Have |
| FR-BAN-016 | Callback: OnAdCollapsed | Nice to Have |
| FR-BAN-017 | Callback: OnAdLeftApplication | Nice to Have |

### 3.5 Mediation Adapters

| Requirement ID | Description | Priority |
|----------------|-------------|----------|
| FR-MED-001 | Support modular adapter selection at build time | Must Have |
| FR-MED-002 | Provide NuGet packages for each adapter | Should Have |
| FR-MED-003 | Document adapter dependencies and setup | Must Have |

**Supported Adapters (Initial Release):**

| Adapter | Package Name | Notes |
|---------|--------------|-------|
| Unity Ads | MonoGame.LevelPlay.Adapter.UnityAds | Included by default |
| Google AdMob | MonoGame.LevelPlay.Adapter.AdMob | Requires AdMob App ID |
| AppLovin | MonoGame.LevelPlay.Adapter.AppLovin | - |
| Meta Audience Network | MonoGame.LevelPlay.Adapter.Meta | - |
| Pangle | MonoGame.LevelPlay.Adapter.Pangle | - |
| Mintegral | MonoGame.LevelPlay.Adapter.Mintegral | - |
| Liftoff Monetize | MonoGame.LevelPlay.Adapter.Liftoff | - |
| Chartboost | MonoGame.LevelPlay.Adapter.Chartboost | - |
| InMobi | MonoGame.LevelPlay.Adapter.InMobi | - |

*Additional adapters can be added based on demand.*

### 3.6 Privacy & Compliance

| Requirement ID | Description | Priority |
|----------------|-------------|----------|
| FR-PRV-001 | Set GDPR consent status | Must Have |
| FR-PRV-002 | Set CCPA opt-out status | Must Have |
| FR-PRV-003 | Set COPPA compliance | Should Have |
| FR-PRV-004 | Set metadata key-value pairs | Should Have |

### 3.7 Lifecycle Management

| Requirement ID | Description | Priority |
|----------------|-------------|----------|
| FR-LCY-001 | Handle Activity onPause | Must Have |
| FR-LCY-002 | Handle Activity onResume | Must Have |
| FR-LCY-003 | Proper resource cleanup on destroy | Must Have |

---

## 4. Non-Functional Requirements

### 4.1 Compatibility

| Requirement ID | Description | Target |
|----------------|-------------|--------|
| NFR-CMP-001 | MonoGame Version | 3.8.x (designed for future compatibility) |
| NFR-CMP-002 | .NET Version | .NET 7.0+ (net7.0-android and above) |
| NFR-CMP-003 | Android Min SDK | API Level 21 (Android 5.0) |
| NFR-CMP-004 | Android Target SDK | API Level 34 (Android 14) |
| NFR-CMP-005 | LevelPlay SDK Version | 9.2.0+ |
| NFR-CMP-006 | Kotlin Version | 1.7.0+ (required by LevelPlay) |

### 4.2 Threading

| Requirement ID | Description |
|----------------|-------------|
| NFR-THR-001 | All callbacks MUST fire on the main/UI thread |
| NFR-THR-002 | Use SynchronizationContext or Android Handler for thread marshalling |
| NFR-THR-003 | Thread-safe access to ad state (IsAdReady, etc.) |

### 4.3 Performance

| Requirement ID | Description |
|----------------|-------------|
| NFR-PRF-001 | Minimal memory overhead from wrapper layer |
| NFR-PRF-002 | No blocking operations on game thread |
| NFR-PRF-003 | Lazy initialization of ad objects |

### 4.4 Error Handling

| Requirement ID | Description |
|----------------|-------------|
| NFR-ERR-001 | All errors exposed via callbacks, not exceptions |
| NFR-ERR-002 | Error codes and messages preserved from SDK |
| NFR-ERR-003 | Graceful degradation if SDK initialization fails |

---

## 5. API Design

### 5.1 Interfaces

```csharp
namespace MonoGame.LevelPlay.Android
{
    // ==================== INITIALIZATION ====================
    
    public interface ILevelPlayAds
    {
        void Initialize(LevelPlayInitRequest request, IInitializationListener listener);
        void SetConsent(bool consent);
        void SetDoNotSell(bool doNotSell);
        void SetIsChildDirected(bool isChildDirected);
        void SetMetaData(string key, string value);
        void OnPause();
        void OnResume();
    }
    
    public class LevelPlayInitRequest
    {
        public string AppKey { get; }
        public string UserId { get; }
        
        public class Builder
        {
            public Builder(string appKey);
            public Builder WithUserId(string userId);
            public LevelPlayInitRequest Build();
        }
    }
    
    public interface IInitializationListener
    {
        void OnInitializationComplete(LevelPlayConfiguration configuration);
        void OnInitializationFailed(LevelPlayInitError error);
    }
    
    public class LevelPlayConfiguration
    {
        public bool IsAdQualityEnabled { get; }
    }
    
    public class LevelPlayInitError
    {
        public int ErrorCode { get; }
        public string ErrorMessage { get; }
    }

    // ==================== REWARDED ADS ====================
    
    public interface IRewardedAd : IDisposable
    {
        string AdUnitId { get; }
        bool IsAdReady { get; }
        
        void SetListener(IRewardedAdListener listener);
        void LoadAd();
        void ShowAd(Activity activity);
        void ShowAd(Activity activity, string placementName);
        
        static bool IsPlacementCapped(string placementName);
    }
    
    public interface IRewardedAdListener
    {
        void OnAdLoaded(LevelPlayAdInfo adInfo);
        void OnAdLoadFailed(LevelPlayAdError error);
        void OnAdDisplayed(LevelPlayAdInfo adInfo);
        void OnAdDisplayFailed(LevelPlayAdError error, LevelPlayAdInfo adInfo);
        void OnAdClosed(LevelPlayAdInfo adInfo);
        void OnAdClicked(LevelPlayAdInfo adInfo);
        void OnAdRewarded(LevelPlayReward reward, LevelPlayAdInfo adInfo);
        void OnAdInfoChanged(LevelPlayAdInfo adInfo);
    }
    
    public class LevelPlayReward
    {
        public string Name { get; }
        public int Amount { get; }
    }

    // ==================== INTERSTITIAL ADS ====================
    
    public interface IInterstitialAd : IDisposable
    {
        string AdUnitId { get; }
        bool IsAdReady { get; }
        
        void SetListener(IInterstitialAdListener listener);
        void LoadAd();
        void ShowAd(Activity activity);
        void ShowAd(Activity activity, string placementName);
        
        static bool IsPlacementCapped(string placementName);
    }
    
    public interface IInterstitialAdListener
    {
        void OnAdLoaded(LevelPlayAdInfo adInfo);
        void OnAdLoadFailed(LevelPlayAdError error);
        void OnAdDisplayed(LevelPlayAdInfo adInfo);
        void OnAdDisplayFailed(LevelPlayAdError error, LevelPlayAdInfo adInfo);
        void OnAdClosed(LevelPlayAdInfo adInfo);
        void OnAdClicked(LevelPlayAdInfo adInfo);
        void OnAdInfoChanged(LevelPlayAdInfo adInfo);
    }

    // ==================== BANNER ADS ====================
    
    public interface IBannerAd : IDisposable
    {
        string AdUnitId { get; }
        Android.Views.View BannerView { get; }
        
        void SetListener(IBannerAdListener listener);
        void SetAdSize(BannerAdSize size);
        void SetPlacementName(string placementName);
        void LoadAd();
        void PauseAutoRefresh();
        void ResumeAutoRefresh();
        void Destroy();
    }
    
    public enum BannerAdSize
    {
        Banner,         // 320x50
        Large,          // 728x90
        MediumRectangle // 300x250 (MREC)
    }
    
    public interface IBannerAdListener
    {
        void OnAdLoaded(LevelPlayAdInfo adInfo);
        void OnAdLoadFailed(LevelPlayAdError error);
        void OnAdDisplayed(LevelPlayAdInfo adInfo);
        void OnAdDisplayFailed(LevelPlayAdInfo adInfo, LevelPlayAdError error);
        void OnAdClicked(LevelPlayAdInfo adInfo);
        void OnAdExpanded(LevelPlayAdInfo adInfo);
        void OnAdCollapsed(LevelPlayAdInfo adInfo);
        void OnAdLeftApplication(LevelPlayAdInfo adInfo);
    }

    // ==================== COMMON DATA CLASSES ====================
    
    public class LevelPlayAdInfo
    {
        public string AdUnitId { get; }
        public string AdFormat { get; }
        public string AdNetwork { get; }
        public string AdNetworkData { get; }
        public double? Revenue { get; }
        public string Precision { get; }
        public string EncryptedCpm { get; }
    }
    
    public class LevelPlayAdError
    {
        public int ErrorCode { get; }
        public string ErrorMessage { get; }
    }

    // ==================== FACTORY ====================
    
    public static class LevelPlayAdsFactory
    {
        public static ILevelPlayAds Create();
        public static IRewardedAd CreateRewardedAd(string adUnitId);
        public static IInterstitialAd CreateInterstitialAd(string adUnitId);
        public static IBannerAd CreateBannerAd(Context context, string adUnitId);
        public static IBannerAd CreateBannerAd(Context context, string adUnitId, BannerAdSize size, string placementName);
    }
}
```

### 5.2 Usage Example

```csharp
using MonoGame.LevelPlay.Android;

public class MyGame : Game, IInitializationListener, IRewardedAdListener
{
    private ILevelPlayAds _levelPlay;
    private IRewardedAd _rewardedAd;
    
    protected override void Initialize()
    {
        base.Initialize();
        
        // Initialize LevelPlay
        _levelPlay = LevelPlayAdsFactory.Create();
        
        var initRequest = new LevelPlayInitRequest.Builder("YOUR_APP_KEY")
            .WithUserId("user123")
            .Build();
        
        _levelPlay.Initialize(initRequest, this);
    }
    
    // IInitializationListener
    public void OnInitializationComplete(LevelPlayConfiguration config)
    {
        // Create and load rewarded ad
        _rewardedAd = LevelPlayAdsFactory.CreateRewardedAd("YOUR_REWARDED_AD_UNIT_ID");
        _rewardedAd.SetListener(this);
        _rewardedAd.LoadAd();
    }
    
    public void OnInitializationFailed(LevelPlayInitError error)
    {
        Console.WriteLine($"Init failed: {error.ErrorMessage}");
    }
    
    // IRewardedAdListener
    public void OnAdLoaded(LevelPlayAdInfo adInfo)
    {
        Console.WriteLine("Rewarded ad loaded!");
    }
    
    public void OnAdLoadFailed(LevelPlayAdError error)
    {
        Console.WriteLine($"Load failed: {error.ErrorMessage}");
    }
    
    public void OnAdRewarded(LevelPlayReward reward, LevelPlayAdInfo adInfo)
    {
        // Grant reward to user
        Console.WriteLine($"User earned {reward.Amount} {reward.Name}!");
    }
    
    // ... other callbacks
    
    public void ShowRewardedAd()
    {
        if (_rewardedAd.IsAdReady)
        {
            _rewardedAd.ShowAd(Activity);
        }
    }
    
    protected override void OnDeactivated(object sender, EventArgs args)
    {
        base.OnDeactivated(sender, args);
        _levelPlay?.OnPause();
    }
    
    protected override void OnActivated(object sender, EventArgs args)
    {
        base.OnActivated(sender, args);
        _levelPlay?.OnResume();
    }
}
```

---

## 6. Project Structure

```
MonoGame.LevelPlay/
├── src/
│   ├── native/
│   │   └── levelplay-wrapper/                    # Android Java wrapper project
│   │       ├── build.gradle.kts
│   │       ├── proguard-rules.pro
│   │       └── src/main/java/
│   │           └── com/monogame/levelplay/
│   │               ├── LevelPlayBridge.java      # Main SDK bridge
│   │               ├── RewardedAdWrapper.java    # Rewarded ad wrapper
│   │               ├── InterstitialAdWrapper.java
│   │               ├── BannerAdWrapper.java
│   │               ├── listeners/                # Callback interfaces
│   │               │   ├── InitListener.java
│   │               │   ├── RewardedAdListener.java
│   │               │   ├── InterstitialAdListener.java
│   │               │   └── BannerAdListener.java
│   │               ├── models/                   # Data models
│   │               │   ├── AdInfo.java
│   │               │   ├── AdError.java
│   │               │   └── Reward.java
│   │               └── utils/
│   │                   └── MainThreadHandler.java
│   │
│   ├── LevelPlayWrapper.Android.Binding/         # Android Binding Library
│   │   ├── LevelPlayWrapper.Android.Binding.csproj
│   │   ├── Transforms/
│   │   │   ├── Metadata.xml
│   │   │   ├── EnumFields.xml
│   │   │   └── EnumMethods.xml
│   │   └── Additions/
│   │       └── (any manual additions)
│   │
│   ├── MonoGame.LevelPlay.Android/               # Main C# wrapper
│   │   ├── MonoGame.LevelPlay.Android.csproj
│   │   ├── ILevelPlayAds.cs
│   │   ├── LevelPlayAds.cs
│   │   ├── Ads/
│   │   │   ├── IRewardedAd.cs
│   │   │   ├── RewardedAd.cs
│   │   │   ├── IInterstitialAd.cs
│   │   │   ├── InterstitialAd.cs
│   │   │   ├── IBannerAd.cs
│   │   │   └── BannerAd.cs
│   │   ├── Listeners/
│   │   │   ├── IInitializationListener.cs
│   │   │   ├── IRewardedAdListener.cs
│   │   │   ├── IInterstitialAdListener.cs
│   │   │   └── IBannerAdListener.cs
│   │   ├── Models/
│   │   │   ├── LevelPlayAdInfo.cs
│   │   │   ├── LevelPlayAdError.cs
│   │   │   ├── LevelPlayReward.cs
│   │   │   ├── LevelPlayConfiguration.cs
│   │   │   └── LevelPlayInitRequest.cs
│   │   ├── Factory/
│   │   │   └── LevelPlayAdsFactory.cs
│   │   └── Internal/
│   │       └── MainThreadDispatcher.cs
│   │
│   └── Adapters/                                 # Mediation adapter packages
│       ├── MonoGame.LevelPlay.Adapter.AdMob/
│       ├── MonoGame.LevelPlay.Adapter.AppLovin/
│       ├── MonoGame.LevelPlay.Adapter.Meta/
│       ├── MonoGame.LevelPlay.Adapter.UnityAds/
│       └── ... (other adapters)
│
├── samples/
│   └── MonoGame.LevelPlay.Sample/                # Sample MonoGame project
│       ├── Game1.cs
│       └── ...
│
├── docs/
│   ├── getting-started.md
│   ├── rewarded-ads.md
│   ├── interstitial-ads.md
│   ├── banner-ads.md
│   └── mediation-adapters.md
│
├── MonoGame.LevelPlay.sln
├── README.md
├── PIRD.md
└── LICENSE
```

---

## 7. Build & Distribution

### 7.1 Build Process

```mermaid
graph LR
    A[Java Wrapper Source] --> B[Gradle Build]
    B --> C[levelplay-wrapper.aar]
    C --> D[Android Binding Project]
    D --> E[LevelPlayWrapper.Android.Binding.dll]
    E --> F[MonoGame.LevelPlay.Android]
    F --> G[NuGet Package]
```

### 7.2 NuGet Packages

| Package | Description | Dependencies |
|---------|-------------|--------------|
| `MonoGame.LevelPlay.Android` | Core wrapper library | LevelPlayWrapper.Android.Binding |
| `MonoGame.LevelPlay.Adapter.AdMob` | Google AdMob adapter | MonoGame.LevelPlay.Android |
| `MonoGame.LevelPlay.Adapter.AppLovin` | AppLovin adapter | MonoGame.LevelPlay.Android |
| `MonoGame.LevelPlay.Adapter.Meta` | Meta Audience Network adapter | MonoGame.LevelPlay.Android |
| `MonoGame.LevelPlay.Adapter.UnityAds` | Unity Ads adapter | MonoGame.LevelPlay.Android |
| ... | Other adapters | ... |

### 7.3 Integration Steps for Developers

1. **Install NuGet Package**
   ```
   dotnet add package MonoGame.LevelPlay.Android
   ```

2. **Add Desired Adapters**
   ```
   dotnet add package MonoGame.LevelPlay.Adapter.AdMob
   dotnet add package MonoGame.LevelPlay.Adapter.AppLovin
   ```

3. **Configure AndroidManifest.xml**
   ```xml
   <uses-permission android:name="android.permission.INTERNET" />
   <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
   <uses-permission android:name="com.google.android.gms.permission.AD_ID"/>
   ```

4. **Initialize in Game**
   ```csharp
   var levelPlay = LevelPlayAdsFactory.Create();
   levelPlay.Initialize(request, listener);
   ```

---

## 8. Testing Strategy

### 8.1 Test Levels

| Level | Description | Tools |
|-------|-------------|-------|
| Unit Tests | Test C# wrapper logic | xUnit, Moq |
| Integration Tests | Test binding with real SDK | Android Emulator |
| Manual Testing | End-to-end ad flow | Physical Devices |
| LevelPlay Test Suite | SDK verification | Built-in LevelPlay tool |

### 8.2 Test Scenarios

| Scenario | Description |
|----------|-------------|
| TC-001 | Initialize SDK successfully |
| TC-002 | Initialize SDK with invalid app key |
| TC-003 | Load rewarded ad successfully |
| TC-004 | Show rewarded ad and receive reward |
| TC-005 | Load interstitial ad successfully |
| TC-006 | Show interstitial ad and close |
| TC-007 | Load banner ad successfully |
| TC-008 | Banner auto-refresh works |
| TC-009 | All callbacks fire on main thread |
| TC-010 | Handle network errors gracefully |
| TC-011 | Multiple ad instances work correctly |
| TC-012 | Placement capping works |
| TC-013 | Lifecycle (pause/resume) handling |

---

## 9. Risks & Mitigations

| Risk | Impact | Probability | Mitigation |
|------|--------|-------------|------------|
| LevelPlay SDK breaking changes | High | Medium | Pin to specific SDK version, document upgrade process |
| Android binding generation issues | Medium | Medium | Use Metadata.xml transforms, manual additions if needed |
| Thread marshalling bugs | High | Low | Comprehensive testing, use established patterns |
| Adapter compatibility issues | Medium | Medium | Test each adapter individually, document known issues |
| MonoGame version incompatibility | Medium | Low | Use minimal dependencies, test across versions |
| Performance overhead | Low | Low | Profile wrapper overhead, optimize hot paths |

---

## 10. Timeline Estimate

| Phase | Tasks | Duration |
|-------|-------|----------|
| **Phase 1: Foundation** | Java wrapper, binding project setup | 1 week |
| **Phase 2: Core Ads** | Rewarded + Interstitial implementation | 1 week |
| **Phase 3: Banner Ads** | Banner implementation + view handling | 3-4 days |
| **Phase 4: Adapters** | Adapter packages, build configuration | 3-4 days |
| **Phase 5: Testing** | Integration testing, bug fixes | 1 week |
| **Phase 6: Documentation** | API docs, samples, guides | 3-4 days |
| **Total** | | **~5 weeks** |

---

## 11. Success Criteria

- [ ] SDK initializes successfully in MonoGame Android project
- [ ] Rewarded ads load, show, and reward correctly
- [ ] Interstitial ads load, show, and close correctly
- [ ] Banner ads display and refresh correctly
- [ ] All callbacks fire on main thread
- [ ] At least 3 mediation adapters working
- [ ] Sample project demonstrates all features
- [ ] NuGet packages published and installable
- [ ] Documentation complete

---

## 12. References

- [LevelPlay Android SDK Integration](https://developers.is.com/ironsource-mobile/android/android-sdk/)
- [LevelPlay Rewarded Ads](https://developers.is.com/ironsource-mobile/android/rewarded-video-integration-android/)
- [LevelPlay Interstitial Ads](https://developers.is.com/ironsource-mobile/android/interstitial-mediation-integration-android/)
- [LevelPlay Banner Ads](https://developers.is.com/ironsource-mobile/android/banner-integration-android/)
- [.NET Android Binding Library](https://learn.microsoft.com/en-us/dotnet/android/binding-libs/binding-java-libs/binding-java-library)
- [MAUI Native Library Interop](https://github.com/CommunityToolkit/Maui.NativeLibraryInterop) (reference architecture)
- [MonoGame Framework](https://monogame.net/)

---

## 13. Appendix

### A. LevelPlay SDK Dependencies

```gradle
dependencies {
    implementation 'com.unity3d.ads-mediation:mediation-sdk:9.2.0'
    
    // Google Play Services (required)
    implementation 'com.google.android.gms:play-services-appset:16.0.0'
    implementation 'com.google.android.gms:play-services-ads-identifier:18.1.0'
    implementation 'com.google.android.gms:play-services-basement:18.1.0'
}
```

### B. Supported Mediation Adapters

| Network | Maven Artifact | Ad Formats |
|---------|---------------|------------|
| Unity Ads | `com.unity3d.ads:unity-ads:4.x.x` | Rewarded, Interstitial, Banner |
| AdMob | `com.google.android.gms:play-services-ads:23.x.x` | Rewarded, Interstitial, Banner |
| AppLovin | `com.applovin:applovin-sdk:12.x.x` | Rewarded, Interstitial, Banner |
| Meta | `com.facebook.android:audience-network-sdk:6.x.x` | Rewarded, Interstitial, Banner |
| Pangle | `com.pangle.global:ads-sdk:5.x.x` | Rewarded, Interstitial, Banner |
| Mintegral | `com.mbridge.msdk.oversea:...` | Rewarded, Interstitial, Banner |
| Liftoff | `com.vungle:vungle-ads:7.x.x` | Rewarded, Interstitial, Banner |
| Chartboost | `com.chartboost:chartboost-sdk:9.x.x` | Rewarded, Interstitial, Banner |
| InMobi | `com.inmobi.monetization:inmobi-ads:10.x.x` | Rewarded, Interstitial, Banner |

### C. ProGuard Rules

```proguard
# MonoGame LevelPlay Wrapper
-keep class com.monogame.levelplay.** { *; }
-keep interface com.monogame.levelplay.** { *; }

# LevelPlay SDK (included in SDK docs)
-keepclassmembers class * implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator *;
}
-keep class com.ironsource.** { *; }
-dontwarn com.ironsource.**
```


documents available here:
https://docs.unity.com/en-us/grow/levelplay/sdk/android/sdk-integration
download sdks through gradle
---

*Document Version: 1.0.0*  
*Last Updated: January 8, 2026*

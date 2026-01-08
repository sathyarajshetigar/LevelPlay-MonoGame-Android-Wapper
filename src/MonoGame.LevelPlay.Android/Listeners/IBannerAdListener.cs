using MonoGame.LevelPlay.Android.Models;

namespace MonoGame.LevelPlay.Android.Listeners;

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

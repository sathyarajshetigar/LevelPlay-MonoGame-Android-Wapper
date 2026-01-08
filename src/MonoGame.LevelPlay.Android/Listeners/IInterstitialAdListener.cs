using MonoGame.LevelPlay.Android.Models;

namespace MonoGame.LevelPlay.Android.Listeners;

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

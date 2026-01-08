using Android.Views;

namespace MonoGame.LevelPlay.Android.Ads;

public interface IBannerAd : IDisposable
{
    string AdUnitId { get; }
    View BannerView { get; }

    void SetListener(Listeners.IBannerAdListener listener);
    void SetAdSize(BannerAdSize size);
    void SetPlacementName(string placementName);
    void LoadAd();
    void PauseAutoRefresh();
    void ResumeAutoRefresh();
    void Destroy();
}

public enum BannerAdSize
{
    Banner,
    Large,
    MediumRectangle
}

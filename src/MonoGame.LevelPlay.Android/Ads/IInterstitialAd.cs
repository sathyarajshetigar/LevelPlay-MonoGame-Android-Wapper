using Android.App;

namespace MonoGame.LevelPlay.Android.Ads;

public interface IInterstitialAd : IDisposable
{
    string AdUnitId { get; }
    bool IsAdReady { get; }

    void SetListener(Listeners.IInterstitialAdListener listener);
    void LoadAd();
    void ShowAd(Activity activity);
    void ShowAd(Activity activity, string placementName);

    static bool IsPlacementCapped(string placementName) => throw new NotImplementedException();
}

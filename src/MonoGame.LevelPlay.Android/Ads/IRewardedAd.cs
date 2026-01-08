using Android.App;

namespace MonoGame.LevelPlay.Android.Ads;

public interface IRewardedAd : IDisposable
{
    string AdUnitId { get; }
    bool IsAdReady { get; }

    void SetListener(Listeners.IRewardedAdListener listener);
    void LoadAd();
    void ShowAd(Activity activity);
    void ShowAd(Activity activity, string placementName);

    static bool IsPlacementCapped(string placementName) => throw new NotImplementedException();
}

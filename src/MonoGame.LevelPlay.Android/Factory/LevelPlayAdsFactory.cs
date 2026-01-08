using Android.Content;
using MonoGame.LevelPlay.Android.Ads;

namespace MonoGame.LevelPlay.Android.Factory;

public static class LevelPlayAdsFactory
{
    public static ILevelPlayAds Create() => throw new NotImplementedException();

    public static IRewardedAd CreateRewardedAd(string adUnitId) => throw new NotImplementedException();

    public static IInterstitialAd CreateInterstitialAd(string adUnitId) => throw new NotImplementedException();

    public static IBannerAd CreateBannerAd(Context context, string adUnitId) => throw new NotImplementedException();

    public static IBannerAd CreateBannerAd(Context context, string adUnitId, BannerAdSize size, string placementName) => throw new NotImplementedException();
}

using MonoGame.LevelPlay.Android.Listeners;
using MonoGame.LevelPlay.Android.Models;

namespace MonoGame.LevelPlay.Android;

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

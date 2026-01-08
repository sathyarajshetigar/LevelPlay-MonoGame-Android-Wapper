using MonoGame.LevelPlay.Android.Models;

namespace MonoGame.LevelPlay.Android.Listeners;

public interface IInitializationListener
{
    void OnInitializationComplete(LevelPlayConfiguration configuration);
    void OnInitializationFailed(LevelPlayInitError error);
}

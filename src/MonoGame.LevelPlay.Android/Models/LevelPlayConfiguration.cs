namespace MonoGame.LevelPlay.Android.Models;

public sealed class LevelPlayConfiguration
{
    public LevelPlayConfiguration(bool isAdQualityEnabled)
    {
        IsAdQualityEnabled = isAdQualityEnabled;
    }

    public bool IsAdQualityEnabled { get; }
}

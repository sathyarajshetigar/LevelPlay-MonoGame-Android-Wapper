namespace MonoGame.LevelPlay.Android.Models;

public sealed class LevelPlayAdError
{
    public LevelPlayAdError(int errorCode, string errorMessage)
    {
        ErrorCode = errorCode;
        ErrorMessage = errorMessage;
    }

    public int ErrorCode { get; }
    public string ErrorMessage { get; }
}

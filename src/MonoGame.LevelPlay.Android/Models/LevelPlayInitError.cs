namespace MonoGame.LevelPlay.Android.Models;

public sealed class LevelPlayInitError
{
    public LevelPlayInitError(int errorCode, string errorMessage)
    {
        ErrorCode = errorCode;
        ErrorMessage = errorMessage;
    }

    public int ErrorCode { get; }
    public string ErrorMessage { get; }
}

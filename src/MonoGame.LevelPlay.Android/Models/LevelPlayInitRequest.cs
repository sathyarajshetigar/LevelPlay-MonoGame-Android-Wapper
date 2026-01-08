namespace MonoGame.LevelPlay.Android.Models;

public sealed class LevelPlayInitRequest
{
    private LevelPlayInitRequest(string appKey, string? userId, bool testModeEnabled)
    {
        AppKey = appKey ?? throw new ArgumentNullException(nameof(appKey));
        UserId = userId;
        IsTestModeEnabled = testModeEnabled;
    }

    public string AppKey { get; }
    public string? UserId { get; }
    public bool IsTestModeEnabled { get; }

    public sealed class Builder
    {
        private readonly string _appKey;
        private string? _userId;
        private bool _testModeEnabled;

        public Builder(string appKey)
        {
            if (string.IsNullOrWhiteSpace(appKey))
            {
                throw new ArgumentException("App key must be provided", nameof(appKey));
            }

            _appKey = appKey;
        }

        public Builder WithUserId(string userId)
        {
            _userId = string.IsNullOrWhiteSpace(userId) ? null : userId;
            return this;
        }

        public Builder EnableTestMode(bool enabled = true)
        {
            _testModeEnabled = enabled;
            return this;
        }

        public LevelPlayInitRequest Build() => new(_appKey, _userId, _testModeEnabled);
    }
}

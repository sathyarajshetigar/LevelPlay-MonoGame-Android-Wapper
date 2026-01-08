namespace MonoGame.LevelPlay.Android.Models;

public sealed class LevelPlayAdInfo
{
    public LevelPlayAdInfo(
        string adUnitId,
        string adFormat,
        string adNetwork,
        string? adNetworkData,
        double? revenue,
        string? precision,
        string? encryptedCpm)
    {
        AdUnitId = adUnitId;
        AdFormat = adFormat;
        AdNetwork = adNetwork;
        AdNetworkData = adNetworkData;
        Revenue = revenue;
        Precision = precision;
        EncryptedCpm = encryptedCpm;
    }

    public string AdUnitId { get; }
    public string AdFormat { get; }
    public string AdNetwork { get; }
    public string? AdNetworkData { get; }
    public double? Revenue { get; }
    public string? Precision { get; }
    public string? EncryptedCpm { get; }
}

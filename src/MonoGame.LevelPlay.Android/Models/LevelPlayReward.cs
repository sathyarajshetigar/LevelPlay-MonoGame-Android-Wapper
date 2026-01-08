namespace MonoGame.LevelPlay.Android.Models;

public sealed class LevelPlayReward
{
    public LevelPlayReward(string name, int amount)
    {
        Name = name;
        Amount = amount;
    }

    public string Name { get; }
    public int Amount { get; }
}

using System.Threading;

namespace MonoGame.LevelPlay.Android.Internal;

internal sealed class MainThreadDispatcher
{
    private readonly SynchronizationContext? _synchronizationContext;

    public MainThreadDispatcher(SynchronizationContext? synchronizationContext = null)
    {
        _synchronizationContext = synchronizationContext ?? SynchronizationContext.Current;
    }

    public void Invoke(Action action)
    {
        if (action is null)
        {
            throw new ArgumentNullException(nameof(action));
        }

        if (_synchronizationContext is null)
        {
            action();
            return;
        }

        _synchronizationContext.Post(_ => action(), null);
    }
}

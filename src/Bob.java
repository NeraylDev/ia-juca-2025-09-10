public class Bob extends Character
{
    private int _timer;
    private State<Bob> _currentState;

    public void IncreaseTimer(int value) { _timer = Math.max(_timer + value, 0); }
    public int GetTimer() { return _timer; }

    public Bob()
    {
        SetState(new CookingState(this));
    }

    @Override
    public void Update()
    {
        if (_currentState != null)
            _currentState.Execute();

        WaitForSeconds(1);
    }

    @Override
    public void SetState(State newState)
    {
        _currentState = newState;
        _currentState.Enter();
    }

    @Override
    public void PrintStats(String message)
    {
        super.PrintStats("[BOB] " + message);
        System.out.println("Timer: " + _timer);
    }
}

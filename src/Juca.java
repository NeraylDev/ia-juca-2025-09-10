public class Juca extends Character {

    private State<Juca> _currentState;

    private int _hunger;
    private int _fatigue;

    public int getHunger() { return _hunger; }
    public int getFatigue() { return _fatigue; }

    public void IncreaseHunger(int increment) { _hunger = Math.max(_hunger + increment, 0); }
    public void IncreaseFatigue(int increment) { _fatigue = Math.max(_fatigue + increment, 0); }

    public Juca()
    {
        _hunger = 0;
        _fatigue = 0;

        SetState(new SleepingState(this));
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
        super.PrintStats("[JUCA] " + message);
        System.out.println
        (
            "Fome: " + _hunger + "\n" +
            "Cansaço: " + _fatigue
        );
    }



}

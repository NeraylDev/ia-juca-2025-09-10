public class Juca {

    private AbstractState _currentState;

    private int _hunger;
    private int _fatigue;

    public int getHunger() { return _hunger; }
    public int getFatigue() { return _fatigue; }

    public void setHunger(int newValue) { _hunger = Math.max(newValue, 0); }
    public void setFatigue(int newValue) { _fatigue = Math.max(newValue, 0); }

    public Juca()
    {
        _hunger = 0;
        _fatigue = 0;

        _currentState = new SleepingState(this);
    }

    public void DoAction()
    {
        _currentState.Execute();
        PrintAttributes(_hunger, _fatigue);

        WaitForSeconds(1);
    }

    public void ChangeState(AbstractState state)
    {
        _currentState = state;
    }

    public void PrintAttributes(int hunger, int fatigue)
    {
        System.out.println
        (
            "Fome: " + hunger + "\n" +
            "Cansaço: " + fatigue + "\n"
        );
    }

    public void WaitForSeconds(float seconds)
    {
        int waitTime = (int)(seconds * 1000);

        try {
            Thread.sleep(waitTime);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}

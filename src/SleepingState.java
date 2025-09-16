public class SleepingState extends AbstractState {

    public SleepingState(Juca juca)
    {
        super(juca);
    }

    @Override
    public void Enter()
    {
        System.out.println("Bateu um sono...");
    }

    public void Execute()
    {
        System.out.println("Dormindo");

        _juca.setHunger(_juca.getHunger() + 1);
        _juca.setFatigue(_juca.getFatigue() - 10);

        if (_juca.getFatigue() <= 0)
            Leave();
    }

    @Override
    public void Leave()
    {
        _juca.setFatigue(0);

        if (_juca.getHunger() <= 10)
            _juca.ChangeState(new WorkingState(_juca));
        else
            _juca.ChangeState(new EatingState(_juca));
    }
}

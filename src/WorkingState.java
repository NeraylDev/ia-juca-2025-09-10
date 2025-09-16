public class WorkingState extends AbstractState
{
    public WorkingState(Juca juca)
    {
        super(juca);
    }

    @Override
    public void Enter()
    {
        System.out.println("Hora de ir para o trabalho!");
    }

    @Override
    public void Execute()
    {
        System.out.println("Trabalhando...");

        _juca.setHunger(_juca.getHunger() + 2);
        _juca.setFatigue(_juca.getFatigue() + 5);

        if (_juca.getFatigue() > 50 || _juca.getHunger() > 10)
            Leave();
    }

    @Override
    public void Leave()
    {
        if (_juca.getFatigue() > 50)
            _juca.ChangeState(new SleepingState(_juca));
        else
            _juca.ChangeState(new EatingState(_juca));
    }
}

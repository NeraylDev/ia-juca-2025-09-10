public class EatingState extends AbstractState
{
    public EatingState(Juca juca)
    {
        super(juca);
    }

    @Override
    public void Enter()
    {
        System.out.println("Bateu uma fome...");
    }

    @Override
    public void Execute()
    {
        System.out.println("Comendo...");

        _juca.setHunger(_juca.getHunger() - 5);

        if (_juca.getHunger() <= 0)
            Leave();
    }

    public void Leave()
    {
        System.out.println("Ufa! Já estou cheio...");
        _juca.ChangeState(new WorkingState(_juca));
    }
}

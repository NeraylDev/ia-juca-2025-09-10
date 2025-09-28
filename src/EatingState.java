public class EatingState extends AbstractState<Juca>
{
    public EatingState(Juca juca)
    {
        super(juca);
    }

    @Override
    public void Enter()
    {
        System.out.print("Bateu uma fome...\n");
    }

    @Override
    public void Execute()
    {
        GetCharacter().PrintStats("Comendo...");

        GetCharacter().IncreaseHunger(-5);

        if (GetCharacter().getHunger() <= 0)
            Leave();
    }

    public void Leave()
    {
        System.out.print("Ufa! Já estou cheio...\n");
        GetCharacter().SetState(new WorkingState(GetCharacter()));
    }
}

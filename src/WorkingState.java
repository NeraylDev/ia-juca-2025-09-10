public class WorkingState extends AbstractState<Juca>
{
    public WorkingState(Juca juca)
    {
        super(juca);
    }

    @Override
    public void Enter()
    {
        System.out.print("Hora de ir para o trabalho!\n");
    }

    @Override
    public void Execute()
    {
        GetCharacter().PrintStats("Trabalhando...");

        GetCharacter().IncreaseHunger(2);
        GetCharacter().IncreaseFatigue(5);

        if (GetCharacter().getFatigue() > 50 || GetCharacter().getHunger() > 10)
            Leave();
    }

    @Override
    public void Leave()
    {
        if (GetCharacter().getFatigue() > 50)
            GetCharacter().SetState(new SleepingState(GetCharacter()));
        else
            GetCharacter().SetState(new EatingState(GetCharacter()));
    }
}

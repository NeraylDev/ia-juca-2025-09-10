public class SleepingState extends AbstractState<Juca> {

    public SleepingState(Juca juca)
    {
        super(juca);
    }

    @Override
    public void Enter()
    {
        System.out.print("Bateu um sono...\n");
    }

    public void Execute()
    {
        GetCharacter().PrintStats("Dormindo...");

        GetCharacter().IncreaseHunger(1);
        GetCharacter().IncreaseFatigue(-10);

        if (GetCharacter().getFatigue() <= 0)
            Leave();
    }

    @Override
    public void Leave()
    {
        if (GetCharacter().getHunger() <= 10)
            GetCharacter().SetState(new WorkingState(GetCharacter()));
        else
            GetCharacter().SetState(new EatingState(GetCharacter()));
    }
}

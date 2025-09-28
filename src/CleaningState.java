public class CleaningState extends AbstractState<Bob>
{

    public CleaningState(Bob bob)
    {
        super(bob);
    }

    @Override
    public void Enter()
    {
        System.out.print("Hora da limpeza!\n");
    }

    @Override
    public void Execute()
    {
        GetCharacter().PrintStats("Limpando...");
        GetCharacter().IncreaseTimer(-1);

        if (GetCharacter().GetTimer() <= 0)
            Leave();
    }

    @Override
    public void Leave()
    {
        GetCharacter().SetState(new CookingState(GetCharacter()));
    }
}

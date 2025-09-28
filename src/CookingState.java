import java.rmi.dgc.Lease;

public class CookingState extends AbstractState<Bob>
{

    public CookingState(Bob bob)
    {
        super(bob);
    }

    @Override
    public void Enter()
    {
        System.out.print("Hora de cozinhar!\n");
    }

    @Override
    public void Execute()
    {
        GetCharacter().PrintStats("Cozinhando...");
        GetCharacter().IncreaseTimer(1);

        if (GetCharacter().GetTimer() >= 5)
            Leave();
    }

    @Override
    public void Leave()
    {
        GetCharacter().SetState(new CleaningState(GetCharacter()));
    }
}

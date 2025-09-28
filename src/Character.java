public abstract class Character implements ICharacter
{

    public abstract void Update();

    public abstract void SetState(State newState);

    public void PrintStats(String message)
    {
        System.out.println("\n" + message);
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

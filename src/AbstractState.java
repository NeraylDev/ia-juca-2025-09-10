public abstract class AbstractState implements State {

    protected Juca _juca;

    public AbstractState(Juca juca)
    {
        _juca = juca;
        Enter();
    }

    public abstract void Execute();

    @Override
    public void Enter() { }

    @Override
    public void Leave() { }

}

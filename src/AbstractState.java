public abstract class AbstractState<C> implements State<C> {

    protected C _character;

    public AbstractState(C character)
    {
        _character = character;
    }

    public abstract void Execute();

    @Override
    public void Enter() { }

    @Override
    public void Leave() { }

    public C GetCharacter() { return _character; }

}

public interface State<C> {
    C GetCharacter();
    void Enter();
    void Execute();
    void Leave();
}

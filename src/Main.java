import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Character> _characterList = new ArrayList<>();
        _characterList.add(new Juca());
        _characterList.add(new Bob());

        while (true)
        {
            for (Character character : _characterList)
            {
                character.Update();
            }
        }

    }
}
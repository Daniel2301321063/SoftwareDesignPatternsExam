package decorator;

public class BasicStudent implements Student {
    @Override
    public void showAbilities() {
        System.out.println("Обикновен студент");
    }
}

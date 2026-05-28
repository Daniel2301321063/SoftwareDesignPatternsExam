package decorator;

public class Telepathy extends StudentDecorator {
    public Telepathy(Student student) {
        super(student);
    }

    @Override
    public void showAbilities() {
        super.showAbilities();
        System.out.println("+ Телепатия");
    }
}

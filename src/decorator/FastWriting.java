package decorator;

public class FastWriting extends StudentDecorator {
    public FastWriting(Student student) {
        super(student);
    }

    @Override
    public void showAbilities() {
        super.showAbilities();
        System.out.println("+ Бързопис");
    }
}

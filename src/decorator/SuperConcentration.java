package decorator;

public class SuperConcentration extends StudentDecorator {
    public SuperConcentration(Student student) {
        super(student);
    }

    @Override
    public void showAbilities() {
        super.showAbilities();
        System.out.println("+ Свръхконцентрация");
    }
}

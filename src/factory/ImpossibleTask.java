package factory;

public class ImpossibleTask implements Task {
    @Override
    public void solve() {
        System.out.println("Студентът се опитва да реши непонятна задача.");
    }
}

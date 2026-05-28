package singleton;

public class University {
    private static University instance;

    private University() {
    }

    public static University getInstance() {
        if (instance == null) {
            instance = new University();
        }
        return instance;
    }

    public void startExam() {
        System.out.println("Контролното започва в университета.");
    }
}
package factory;

public class TaskFactory {
    public static Task createTask(String studentType) {
        switch (studentType) {
            case "Вундеркинд":
                return new ImpossibleTask();
            case "Фитнес маниак":
                return new EasyTask();
            case "Калитко":
                return new FunnyTask();
            default:
                return new EasyTask();
        }
    }
}

import singleton.University;
import factory.Task;
import factory.TaskFactory;
import decorator.*;
import strategy.*;

public class Main {
    public static void main(String[] args) {

        University university = University.getInstance();
        university.startExam();

        System.out.println();

        Task task = TaskFactory.createTask("Вундеркинд");
        task.solve();

        System.out.println();

        Student student = new BasicStudent();
        student = new SuperConcentration(student);
        student = new FastWriting(student);
        student = new Telepathy(student);
        student.showAbilities();

        System.out.println();

        StudentArrival arrival = new StudentArrival(new Teleportation());
        arrival.arriveAtUniversity();
    }
}

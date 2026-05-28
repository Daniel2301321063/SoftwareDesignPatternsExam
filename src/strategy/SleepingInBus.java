package strategy;

public class SleepingInBus implements ArrivalStrategy {
    @Override
    public void arrive() {
        System.out.println("Студентът пристига след спане в автобус.");
    }
}

package strategy;

public class RunningAndJumping implements ArrivalStrategy {
    @Override
    public void arrive() {
        System.out.println("Студентът пристига с тичане и подскачане.");
    }
}

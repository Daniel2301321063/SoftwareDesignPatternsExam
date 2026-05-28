package strategy;

public class StudentArrival {
    private ArrivalStrategy strategy;

    public StudentArrival(ArrivalStrategy strategy) {
        this.strategy = strategy;
    }

    public void arriveAtUniversity() {
        strategy.arrive();
    }
}

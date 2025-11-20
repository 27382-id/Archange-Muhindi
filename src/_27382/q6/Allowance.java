package _27382.q6;

public class Allowance  {
    private double overtimeHours;
    private double overtimeRate; // per hour
    private double bonuses;

    public Allowance(double overtimeHours, double overtimeRate, double bonuses) {

        if (overtimeHours < 0 || overtimeRate < 0 || bonuses < 0)
            throw new IllegalArgumentException("Values must be ≥ 0");

        this.overtimeHours = overtimeHours;
        this.overtimeRate = overtimeRate;
        this.bonuses = bonuses;
    }


    public double getOvertimeHours() {
        return overtimeHours;
    }

    public double getOvertimeRate() {
        return overtimeRate;
    }

    public double getBonuses() {
        return bonuses;
    }
}

package _27382.q6;

public class Deduction  {

    private double Payetax;
    private double loanDeduction;
    private double rssbContribution;


    public Deduction(double payetax, double loanDeduction, double rssbContribution) {

        if (payetax < 0 || loanDeduction < 0)
            throw new IllegalArgumentException("Values must be ≥ 0");


        Payetax = payetax;
        this.loanDeduction = loanDeduction;
        this.rssbContribution = rssbContribution;
    }

    public double getPayetax() {
        return Payetax;
    }

    public double getLoanDeduction() {
        return loanDeduction;
    }

    public double getRssbContribution() {
        return rssbContribution;
    }
}

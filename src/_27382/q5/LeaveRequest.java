package _27382.q5;

public class LeaveRequest  {

    private String requestDate;
    private String reason;
    private boolean approved;

    public LeaveRequest(String requestDate, String reason, boolean approved) {

        if (reason.isEmpty())
            throw new IllegalArgumentException("Reason cannot be empty");

        this.requestDate = requestDate;
        this.reason = reason;
        this.approved = approved;
    }

    public String getRequestDate() { return requestDate; }
    public String getReason() { return reason; }
    public boolean isApproved() { return approved; }





}



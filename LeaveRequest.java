public class LeaveRequest {
    int requestId;
    Employee employee;
    int days;
    String reason;
    String status = "";

    public LeaveRequest(int requestId, Employee employee, int days, String reason){
        this.requestId = requestId;
        this.employee = employee;
        this.days = days;
        this.reason = reason;
    }
}


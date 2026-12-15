
public class Manager {

    public void viewEmployeeInfo(Employee employee){
        System.out.println("사번:" + employee.empNo + " 이름:" + employee.name + " 총 연차:" + employee.totalLeave + " 사용 연차:" + employee.usedLeave + " 잔여 연차:" + employee.remainLeave);
    }

    public void approve(LeaveRequest request){
        Employee employee = request.employee;
        if (request.status.equals("대기") && request.days <= employee.remainLeave) {
            employee.usedLeave = employee.usedLeave + request.days;
            employee.remainLeave = employee.totalLeave - employee.usedLeave;
            request.status = "승인";
            System.out.println(employee.name + " 휴가를 승인했습니다");
        }
        else
            System.out.println("승인할 수 없습니다");
    }

    public void reject(LeaveRequest request){
        if (request.status.equals("대기")) {
            request.status = "거절";
            System.out.println(request.employee.name + " 휴가를 거절했습니다");
        }
        else
            System.out.println("거절할 수 없습니다");
    }
}
 
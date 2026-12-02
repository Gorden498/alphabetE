public class Employee {
    int empNo = 0;
    String name = "";
    public int totalLeave = 15;
    int usedLeave = 0;
    int remainLeave = totalLeave - usedLeave;

    void Employee(int empNo, String name){
        this.empNo = empNo;
        this.name = name;

    }

    public int apply(int usedLeave){
        System.out.println("휴가 신청 날짜 수:"+ usedLeave);
        if (usedLeave <= totalLeave && usedLeave >= 0) {
            System.out.println("휴가를 신청했습니다");
            LeaveRequest = new(usedLeave);
        }
        else
            System.out.println("잔여 일수가 부족합니다");
        return usedLeave;
    }

    public void viewHistory(){
        System.out.println("휴가 신청 상황을 조회합니다");

    }
    public void main(){
        System.out.println("작동시작");
    }

}

public class Employee {
    int empNo = 0;
    String name = "";
    public int totalLeave = 15;
    int usedLeave = 0;
    int remainLeave = totalLeave - usedLeave;

    public Employee(int empNo, String name){
        this.empNo = empNo;
        this.name = name;
    }

 //휴가조회
    public void list(){
        System.out.println(name + " 총 연차:" + totalLeave + " 사용 연차:" + usedLeave + " 잔여 연차:" + remainLeave);
    }

    public void apply(LeaveRequest request){
        System.out.println(name + " 휴가 신청 날짜 수:" + request.days);
        if (request.days <= remainLeave && request.days > 0) {
            request.status = "대기";
            System.out.println("휴가를 신청했습니다");
        }
        else {
            request.status = "실패";
            System.out.println("잔여 일수가 부족합니다");
        }
    }

    public void viewHistory(LeaveRequest request){
        System.out.println(name + " 휴가 신청 상황을 조회합니다");
        System.out.println("신청번호:" + request.requestId + " 일수:" + request.days + " 사유:" + request.reason + " 상태:" + request.status);
    }

    public static void main(String[] args){
        System.out.println("작동시작");

        Manager manager = new Manager();
        Employee kim = new Employee(1, "김철수");
        Employee lee = new Employee(2, "이영희");

        // 1. 직원 목록 조회
        manager.viewEmployeeInfo(kim);
        manager.viewEmployeeInfo(lee);

        // 2. 김철수 3일 신청
        LeaveRequest request1 = new LeaveRequest(1, kim, 3, "여행");
        kim.apply(request1);

        // 3. 이영희 20일 신청 (실패)
        LeaveRequest request2 = new LeaveRequest(2, lee, 20, "해외여행");
        lee.apply(request2);

        // 4. 이영희 5일 다시 신청
        LeaveRequest request3 = new LeaveRequest(3, lee, 5, "가족 행사");
        lee.apply(request3);

        // 5. 김철수 승인
        manager.approve(request1);

        // 6. 이영희 거절
        manager.reject(request3);

        // 7. 사용 내역, 잔여 연차 조회
        kim.viewHistory(request1);
        kim.list();
        lee.viewHistory(request2);
        lee.viewHistory(request3);
        lee.list();
    }
}

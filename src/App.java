import java.util.ArrayList;
import java.util.Collections;
public class App {
    public static void main(String[] args) {
        ArrayList<Staff> staffList = new ArrayList<>();
        staffList.add(new Staff("00101", "Alice", 35, "Manager", "Management", 10));
        staffList.add(new Staff("00102", "Bob", 28, "Ride Operator", "Operations", 4));
        staffList.add(new Staff("00103", "Carol", 32, "Inspector", "Maintenance", 7));

        ArrayList<Visitor> visitorList= new ArrayList<>();
        visitorList.add(new Visitor("00201", "Tom", 20, "VIP Ticket"));
        visitorList.add(new Visitor("00202", "Lily", 15));
        visitorList.add(new Visitor("00203","Jack", 42,"Family Ticket"));
        visitorList.add(new Visitor("00204", "Emma", 12));
        visitorList.add(new Visitor("00205", "David",27,"VIP Ticket"));
        
        for (Staff staff: staffList){
            System.out.println(staff);
        }

        Collections.sort(visitorList);
        for (Visitor visitor : visitorList){
            System.out.println(visitor);
        }

        // Create a show with a maximum batch size of 20 visitors
        // 测试 Show 类
        System.out.println("\n===== Show Test =====");
        Show magicShow = new Show("MagicShow", "S001", 2);
        magicShow.setOperator(staffList.get(1));
        // 测试是否支持取消工作人员，以及没有工作人员是否可以运行
        magicShow.setOperator(null);
        magicShow.runCycle();
        magicShow.addVisitor(visitorList.get(1));
        magicShow.addVisitor(visitorList.get(3));
        magicShow.addVisitor(visitorList.get(4));
        magicShow.runCycle();

        // 测试Ride类
        System.out.println("\n===== Ride Test =====");
        Ride thunderCoaster = new Ride("Thunder Coaster", "R001", 2);
        // 测试队伍为空时
        System.out.println(thunderCoaster.removeNextVisitor());
        thunderCoaster.setOperator(staffList.get(1));
        // 测试是否支持取消工作人员分配
        //thunderCoaster.setOperator(null);
        //thunderCoaster.runCycle();
        thunderCoaster.addVisitor(visitorList.get(1));
        thunderCoaster.addVisitor(visitorList.get(2));
        thunderCoaster.addVisitor(visitorList.get(3));
        thunderCoaster.addVisitor(visitorList.get(3));
        // 测试先进先出
        thunderCoaster.displayWaitingLine();
        thunderCoaster.removeNextVisitor();
        thunderCoaster.displayWaitingLine();
        // 测试处于检查状态是否可以运行
        thunderCoaster.setClosedForInspection(true);
        thunderCoaster.runCycle();
        // 测试是否可以成功运行
        thunderCoaster.setClosedForInspection(false);
        thunderCoaster.runCycle();
        // 测试排队逻辑是否成立
        thunderCoaster.runCycle();
        // 测试是否可以多次排队
        thunderCoaster.addVisitor(visitorList.get(3));
        thunderCoaster.runCycle();
        // 测试是否可以添加null
        thunderCoaster.addVisitor(null);

        // 显示历史记录、获取历史人数、按年龄排序
        System.out.println("===展示历史记录===");
        thunderCoaster.displayServedHistory();
        System.out.println(" ");
        System.out.println("历史记录总人数： " + thunderCoaster.getServedHistoryCount());
        System.out.println(" ");
        System.out.println("===按年龄排序展示历史记录===");
        thunderCoaster.displayServedHistoryByAge();
        System.out.println(" ");
        System.out.println("===按姓名和年龄排序展示历史记录===");
        thunderCoaster.displayServedHistoryByName();
    }
}

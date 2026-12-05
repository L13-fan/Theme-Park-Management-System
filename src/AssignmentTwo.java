
import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class AssignmentTwo {

    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        ThemeParkManager manager = new ThemeParkManager();
        displayMainMenu(manager);

        
        
    }

    private static void displayMainMenu(ThemeParkManager manager){
       
        while(true){

             // 显示主菜单
            System.out.println("==== Interactive Management Mode ===="
            + "\n1. Manage Visitors"
            + "\n2. Manage Staff"
            +  "\n3. Manage Attractions"
            + "\n4. Manage Inspections"
            + "\n5. View Park Statistics"
            + "\n6. Save Park"
            + "\n7. Load Park"
            + "\n0. Return to Main Menu"
            + "\nPlease select an option: ");   

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0){
                return;
            }

            switch (choice) {
                case 1:
                    manageVisitors(manager);
                    break;
                case 2:
                    manageStaff(manager);
                    break;
                case 3:
                    manageAttraction(manager);
                    break;
                case 4:
                    // TODO Manage Inspections
                    break;
                case 5:
                    // TODO View Park Statistics
                    break;
                case 6:
                    // TODO Save Park
                    break;
                case 7:
                    // TODO Load Park
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }
    }

    private static void manageVisitors(ThemeParkManager manager){

        while (true) { 
            System.out.println("==== Manage Visitors ====");
            System.out.println("1. Add Visitor");
            System.out.println("2. Find Visitor");
            System.out.println("3. View All Visitors");
            System.out.println("0. Return to Interactive Menu");

            System.out.println("Please select an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("请输入游客ID：");
                    String visitorId = scanner.nextLine();
                    
                    System.out.println("请输入游客姓名：");
                    String name = scanner.nextLine();

                    System.out.println("请输入游客年龄：");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("请输入票种：");
                    String ticketType = scanner.nextLine();

                    try {
                        Visitor visitor = new Visitor(visitorId, name, age, ticketType);
                        boolean success = manager.addVisitor(visitor);

                        if (success) {
                            System.out.println("游客添加成功！");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("输入错误：" + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("请输入要查找的游客的ID：");
                    String id = scanner.nextLine();

                    Visitor visitor2 = manager.findVisitor(id);
                    if (visitor2 != null){
                        System.out.println(visitor2);
                    } else {
                        System.out.println("未找到该游客");
                    }
                    break;
                case 3:
                    ArrayList<Visitor> visitors = manager.getAllVisitors();
                    if (visitors.isEmpty()){
                        System.out.println("No visitors found.");
                    } else {
                        for (Visitor visitor : visitors){
                            System.out.println(visitor);
                        }
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }

        }
    }

    // 
    private static void manageStaff(ThemeParkManager manager){
        while (true) { 
            System.out.println("==== Manage Staff ====\n" + //
                                "1. Add Staff\n" + //
                                "2. Find Staff\n" + //
                                "3. View All Staff\n" + //
                                "0. Return to Interactive Menu\n" + //
                                "Please select an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("请输入工作人员ID：");
                    String staffId = scanner.nextLine();
                    
                    System.out.println("请输入工作人员姓名：");
                    String name = scanner.nextLine();

                    System.out.println("请输入工作人员年龄：");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("请输入工作人员职位：");
                    String position = scanner.nextLine();

                    System.out.println("请输入工作人员的部门：");
                    String department = scanner.nextLine();

                    System.out.println("请输入工作人员工作年限： ");
                    int workYears = scanner.nextInt();
                    scanner.nextLine();

                    try {
                        Staff staff = new Staff(staffId, name, age, position,department, workYears);
                        boolean result = manager.addStaff(staff);

                        if (result){
                            System.out.println("工作人员添加成功！");
                        } 
                    } catch (IllegalArgumentException e) {
                        System.out.println("输入错误：" + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("请输入需要查询的工作人员的ID：");
                    String id = scanner.nextLine();
                    
                    Staff staff1 = manager.findStaff(id);
                    if (staff1 != null){
                        System.out.println(staff1);
                    } else {
                        System.out.println("未找到该工作人员");
                    }
                    
                    break;
                case 3:
                    ArrayList<Staff> staffs = manager.getAllStaff();
                    if (staffs.isEmpty()){
                        System.out.println("No staff found.");
                    } else {
                        for (Staff staff2 : staffs){
                            System.out.println(staff2);
                        }
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }
    }

    private static void manageAttraction(ThemeParkManager manager){
        while (true) { 
            System.out.println("==== Manage Attractions ====");
            System.out.println("1. Add Attraction");
            System.out.println("2. Find Attraction");
            System.out.println("3. View All Attractions");
            System.out.println("0. Return to Interactive Menu");
            System.out.println("Please select an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("请输入设施名称：");
                    String name = scanner.nextLine();

                    System.out.println("请输入设施ID：");
                    String id = scanner.nextLine();

                    boolean validInput = false;
                    int maxNumber = 0;

                    while (!validInput){
                        System.out.println("请输入最大服务人数：");
                        

                        // 防止输入abc导致程序报错
                        try {
                            maxNumber = scanner.nextInt();
                            scanner.nextLine();

                            validInput = true;

                        } catch (InputMismatchException e) {
                            System.out.println("请输入有效的整数！");
                            scanner.nextLine();
                        }
                        
                    }

                    try {
                     
                                if (id.startsWith("R")) {
                                    Ride ride = new Ride(name, id, maxNumber);
                                    manager.addAttraction(ride);
                                } else if (id.startsWith("S")) {
                                    Show show = new Show(name, id, maxNumber);
                                    manager.addAttraction(show);
                                } else {
                                    System.out.println("Invalid Attraction ID. ID must start with R or S.");
                                    break;
                                }

                            } catch (IllegalArgumentException e) {
                                System.out.println("输入错误：" + e.getMessage());
                            }   

                    break;

                case 2:
                    System.out.println("请输入需要查询的设施ID：");
                    String id2 = scanner.nextLine();
                    Attraction attraction = manager.findAttraction(id2);

                    if (attraction != null){
                        System.out.println(attraction);
                    }

                    break;
                
                case 3:
                    HashMap<String, Attraction> attractions = manager.getAttractions();

                    if (attractions.isEmpty()){
                        System.out.println("No attraction found.");
                    } else {
                        for (Attraction attraction1 : attractions.values()){
                            System.out.println(attraction1);
                        }
                    }

                    break;
                
                case 0:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }
    }

    
}
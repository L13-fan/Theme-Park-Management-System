
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class ThemeParkManager {
    private HashMap<String, Attraction> attractions;
    private HashSet<Visitor> uniqueVisitors;
    private ArrayList<Inspection> inspectionTargets;
    private HashMap<String, Visitor> visitors;
    private HashMap<String, Staff> staffMap;
    private HashMap<String, String> operatorRelations;
    private HashMap<String, ArrayList<String>> waitingLineRelation;
    private HashMap<String, ArrayList<String>> servedHistoryRelation;
    private ArrayList<InspectionRecord> inspectionHistory;

    // 构造方法，初始化HashMap和HashSet
    public ThemeParkManager(){
        this.attractions = new HashMap<>();
        this.uniqueVisitors = new HashSet<>();
        inspectionTargets = new ArrayList<>();
        this.visitors = new HashMap<>();
        this.staffMap = new HashMap<>();
        this.operatorRelations = new HashMap<>();
        this.waitingLineRelation = new HashMap<>();
        this.servedHistoryRelation = new HashMap<>();
        this.inspectionHistory = new ArrayList<>();
    }

    // Attraction 的getter 方法, 返回副本，只能查看设施，而不能直接修改管理器内部的 HashMap
    public HashMap<String, Attraction> getAttractions(){
        return new HashMap<>(attractions);
    }

    // 添加设施对象方法
    public boolean addAttraction(Attraction attraction){
        // 检查传入的attraction是否为null
        if (attraction == null){
            System.out.println("attraction为null，请重新输入有效值");
            return false;
        }
        // 检查这个 ID 是否已经存在
        if (attractions.containsKey(attraction.getIdentifier())){
            System.out.println("这个游乐设施已存在，请勿重复输入");
            return false;
        }
        attractions.put(attraction.getIdentifier(),attraction);
        System.out.println("ID: " + attraction.getIdentifier() + " | " + attraction.getName());
        return true;
    }

    // 根据ID查找设施方法
    public Attraction findAttraction(String identifier){
        
        if (identifier == null || identifier.isBlank()){
            System.out.println("identifier为空，请输入有效值");
            return null;
        }
        Attraction temp = attractions.get(identifier);
        if (temp == null){
            System.out.println("未找到该设施");
        } 
        return temp;
        
    }

    // 获取整个公园的服务总次数方法
    public int getTotalServedCount(){
        int total = 0;
        for (Attraction attraction : attractions.values()){
            total += attraction.getServedHistoryCount();
        }
        return total;
    }

    // 获取整个公园不重复服务人数方法
    public int getUniqueVisitorCount(){
        uniqueVisitors.clear();
        for (Attraction attraction : attractions.values()){
            for (Visitor visitor : attraction.getServedHistory()){
                uniqueVisitors.add(visitor);
            }
        }
        return uniqueVisitors.size();
    }
    
    // 添加到InspectionTarget
    public void addInspectionTarget(Inspection target){
        inspectionTargets.add(target);
    }

    // 统一检查所有需要检查的对象
    public void inspectAll(){
        for (Inspection inspection : inspectionTargets){
            System.out.println(inspection.inspect());
        }
    }

    // Visitors添加方法
    public boolean addVisitor(Visitor visitor){
        if (visitor == null){
            System.out.println("Visitor 不能为null");
            return false;
        }
        if (visitors.containsKey(visitor.getId())){
            System.out.println("该游客已存在，请勿重复添加");
            return false;
        }
        visitors.put(visitor.getId(), visitor);
        return true;
    }

    // 通过Visitor的ID找到Visitior这个对象
    public Visitor findVisitor(String id){
        if (id == null || id.isBlank()){
            System.out.println("ID 为空字符串或为null，请输入有效值");
            return null;
        }
        return visitors.get(id);
    }

    // staff添加方法
    public boolean addStaff(Staff staff){
        if (staff == null){
            System.out.println("staff 为空，请输入有效值");
            return false;
        }
        if (staffMap.containsKey(staff.getId())){
            System.out.println("该工作人员已添加，请勿重复添加");
            return false;
        }
        staffMap.put(staff.getId(), staff);
        return true;
    }

    // 通过ID查找工作人员方法
    public Staff findStaff(String id){
        if (id == null || id.isBlank()){
            System.out.println("id 为空，请输入有效值");
            return null;
        }
        return staffMap.get(id);
    }

    // 保存公园相关信息
    public void savePark(String fileName){
        
        // 负责捕获文件打开、写入以及关闭过程中出现的 IOException
        try{
        
        // 负责打开文件、写入数据，并在结束时自动关闭文件
        // 保存staffMap中的信息到文件
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))){
            for (Staff staff : staffMap.values()){
                String line = "STAFF|" + staff.getId() + "|" 
                            + staff.getName() + "|" + staff.getAge() 
                            + "|" + staff.getPosition() + "|" 
                            + staff.getDepartment() + "|" 
                            + staff.getWorkYears();
                writer.write(line);
                writer.newLine();
            }

            // 保存visitors 信息
            for (Visitor visitor : visitors.values()){
                String line = "VISITOR|" + visitor.getId() + "|" 
                            + visitor.getName() + "|" + visitor.getAge()
                            + "|" + visitor.getTicketType();
                writer.write(line);
                writer.newLine();
            }

            // 保存设施信息
            for (Attraction attraction : attractions.values()){
                if (attraction instanceof Ride){
                    
                    // 进行类型转换
                    Ride ride = (Ride) attraction;
                    
                    // 先判断是否有操作员
                    String operatorId = "NONE";
                    if (ride.getOperator() != null){
                        operatorId = ride.getOperator().getId();
                    }
                    
                    String line = "RIDE|" + ride.getIdentifier() + "|"
                                + ride.getName()  + "|" + ride.getMaxBatchSize()
                                + "|" + operatorId + "|"
                                + ride.isClosedForInspection() + "|"
                                + ride.isSafetyEquipmentWorking() + "|"
                                + ride.isEquipmentWorking();
                    writer.write(line);
                    writer.newLine();
                }
                else if (attraction instanceof Show){
                    
                    // 进行类型转换
                    Show show = (Show) attraction;

                    // 先判断是否有操作员
                    String operatorId = "NONE";
                    if (show.getOperator() != null){
                        operatorId = show.getOperator().getId();
                    }

                    String line = "SHOW|" + show.getIdentifier() + "|"
                                + show.getName() + "|" + show.getMaxBatchSize()
                                + "|" + operatorId;
                    writer.write(line);
                    writer.newLine();
                }
            }

            // 保存等待队列
            for (Attraction attraction : attractions.values()){
                for (Visitor visitor : attraction.getWaitingLine()){
                    String line = "WAITING|" + attraction.getIdentifier() + "|"
                                + visitor.getId();
                    writer.write(line);
                    writer.newLine();
                }
            }

            // 保存已服务记录
            for (Attraction attraction : attractions.values()){
                for (Visitor visitor : attraction.getServedHistory()){
                    String line = "SERVED|" + attraction.getIdentifier() + "|"
                                + visitor.getId();
                    writer.write(line);
                    writer.newLine();
                }
            }
        }
            System.out.println("数据备份成功");
        } catch (IOException e) {
            System.out.println("文件写入失败：" + e.getMessage());
        }
        
    }

    // 恢复信息
    public void loadPark(String fileName){

        // 清空
        operatorRelations.clear();
        waitingLineRelation.clear();
        servedHistoryRelation.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))){
            String line;
            
            // 防止一行出错直接终端其他行的读取
            int lineNumber = 0;

            // 记录成功创建对象的记录数量
            int restoredCount = 0;

            // 记录格式错误、未知类型等未能正常处理的记录
            int failedCount = 0;

            while ((line = reader.readLine()) != null){

                lineNumber ++;

                try {
                    String[] parts = line.split("\\|", -1);

                    // 判断记录类型
                    if (parts[0].equals("VISITOR")){

                        // 先判断字段数量是否正确
                        if (parts.length != 5) {
                            throw new IllegalArgumentException("VISITOR 字段数量错误");
                        }

                        Visitor visitor = new Visitor(parts[1], parts[2], Integer.parseInt(parts[3]), parts[4]);
                        if (addVisitor(visitor)){
                            restoredCount ++;
                        } else {
                            failedCount ++;
                        }
                        
                    } else if (parts[0].equals("STAFF")){

                        // 先判断字段数量是否正确
                        if (parts.length != 7) {
                            throw new IllegalArgumentException("STAFF 字段数量错误");
                        }

                        Staff staff = new Staff(parts[1], parts[2], Integer.parseInt(parts[3]), parts[4],parts[5],Integer.parseInt(parts[6]));
                        if (addStaff(staff)){
                            restoredCount ++;
                        } else {
                            failedCount ++;
                        }
                        

                    } else if (parts[0].equals("RIDE")){

                        // 先判断字段数量是否正确
                        if (parts.length != 8) {
                            throw new IllegalArgumentException("RIDE 字段数量错误");
                        }
                    
                        // 先检查boolen值是否为true或false
                        if ((!parts[5].equalsIgnoreCase("true") && !parts[5].equalsIgnoreCase("false"))
                                || (!parts[6].equalsIgnoreCase("true") && !parts[6].equalsIgnoreCase("false"))
                                || (!parts[7].equalsIgnoreCase("true") && !parts[7].equalsIgnoreCase("false"))) {
                            throw new IllegalArgumentException("布尔值格式错误");
                        }

                        Ride ride = new Ride(parts[2], parts[1], Integer.parseInt(parts[3]));
                        ride.setClosedForInspection(Boolean.parseBoolean(parts[5]));
                        ride.setSafetyEquipmentWorking(Boolean.parseBoolean(parts[6]));
                        ride.setEquipmentWorking(Boolean.parseBoolean(parts[7]));
                        if (addAttraction(ride)){
                            addInspectionTarget(ride);
                            restoredCount ++;

                            // 防止先读的Ride对象，把操作员用HashMap单独保存，Key为设施的ID
                            if (!(parts[4].equals("NONE"))){
                                operatorRelations.put(ride.getIdentifier(), parts[4]);
                            } 

                        } else {
                            failedCount ++;
                        }

                    } else if (parts[0].equals("SHOW")){

                        // 先判断字段数量是否正确
                        if (parts.length != 5) {
                            throw new IllegalArgumentException("SHOW 字段数量错误");
                        }

                        Show show = new Show(parts[2], parts[1], Integer.parseInt(parts[3]));
                        if (addAttraction(show)){
                            restoredCount ++;
                            // 暂存操作员关系，等 Staff 和 Attraction 都创建完成后再恢复，Key为设施的ID
                            if (!(parts[4].equals("NONE"))){
                                operatorRelations.put(show.getIdentifier(), parts[4]);
                            } 

                        } else {
                            failedCount ++;
                        }

                    } else if (parts[0].equals("WAITING")){

                        // 先判断字段数量是否正确
                        if (parts.length != 3) {
                            throw new IllegalArgumentException("WAITING 字段数量错误");
                        }
                        
                        // 暂存waitingLine关系，等 Visitor 和 Attraction 都创建完成后再恢复
                        // 因为一个游客可以多次排队，所以创建HashMap 外层循环 + ArrayList 内层循环，表示一对多关系
                        if (!(waitingLineRelation.containsKey(parts[1]))){
                            waitingLineRelation.put(parts[1], new ArrayList<>());
                        }
                        waitingLineRelation.get(parts[1]).add(parts[2]);

                    } else if (parts[0].equals("SERVED")){
                        
                        // 先判断字段数量是否正确
                        if (parts.length != 3) {
                            throw new IllegalArgumentException("SERVED 字段数量错误");
                        }

                        // 暂存servedHistory关系，等 Visitor 和 Attraction 都创建完成后再恢复
                        // 因为一个游客可以被多次服务，所以创建HashMap 外层循环 + ArrayList 内层循环，表示一对多关系
                        if (!(servedHistoryRelation.containsKey(parts[1]))){
                            servedHistoryRelation.put(parts[1], new ArrayList<>());
                        }
                        servedHistoryRelation.get(parts[1]).add(parts[2]);

                    } else {
                        failedCount ++;
                        System.out.println("第 " + lineNumber + " 行记录类型未知，已跳过");
                    }

                    } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e){
                        failedCount ++;
                        System.out.println("第 " + lineNumber + " 行记录格式错误，已跳过：" + e.getMessage());
                    }
                }

                // 统一更改操作员信息
                for (String attractionID : operatorRelations.keySet()){
                    Attraction attraction = attractions.get(attractionID);
                    Staff staff = staffMap.get(operatorRelations.get(attractionID));
                    
                    if (attraction != null && staff != null){
                        attraction.setOperator(staff);
                    } else {
                        failedCount ++;
                        System.out.println("操作员关系恢复失败：" + attractionID);
                    }            
                }

            // 统一恢复waitingLine
            for (String attractionId : waitingLineRelation.keySet()){
                Attraction attraction = findAttraction(attractionId);
                if (attraction != null){
                    for (String visitorId : waitingLineRelation.get(attractionId)){
                        Visitor visitor = findVisitor(visitorId);
                        if (visitor != null){
                            attraction.restoreWaitingVisitor(visitor);
                            restoredCount ++;
                        } else {
                            failedCount ++;
                        }
                    }
                } else {
                    failedCount += waitingLineRelation.get(attractionId).size();
                }
            }

            // 统一恢复servedHistory
            for (String attractionID : servedHistoryRelation.keySet()){
                Attraction attraction = findAttraction(attractionID);
                if (attraction != null){
                    for (String visitorId : servedHistoryRelation.get(attractionID)){
                        Visitor visitor = findVisitor(visitorId);

                        if (visitor != null){
                            attraction.restoreServedVisitor(visitor);
                            restoredCount ++;
                        } else {
                            failedCount ++;
                        }
                    }
                } else {
                    failedCount += servedHistoryRelation.get(attractionID).size();
                }
            }

            if (restoredCount > 0 && failedCount == 0) {
                System.out.println("公园数据全部恢复成功！");
            } else if (restoredCount > 0) {
                System.out.println("公园数据部分恢复成功！");
            } else {
                System.out.println("公园数据恢复失败，没有成功恢复任何记录！");
            }

            System.out.println("成功恢复数据项：" + restoredCount);
            System.out.println("恢复失败数据数：" + failedCount);
        

        } catch (IOException e){
            System.out.println("读取文件失败" + e.getMessage());
        }

        
    }

    // 显示所有游客
    public ArrayList<Visitor> getAllVisitors(){
        return new ArrayList<>(visitors.values());
    }
    
    // 显示所有工作人员
    public ArrayList<Staff> getAllStaff(){
        return new ArrayList<>(staffMap.values());
    }

    // 添加检查记录方法
    public void addInspectionRecord(InspectionRecord record){
        if (record != null){
            inspectionHistory.add(record);
        } else {
            System.out.println("记录不能为空。");
        }
    }

    // 查看检查记录的getter方法
    public ArrayList<InspectionRecord> getInspectionHistory(){
        return new ArrayList<>(inspectionHistory);
    }

    // 查找某条检查记录方法
    public ArrayList<InspectionRecord> findInspectionHistory(String id){
        ArrayList<InspectionRecord> records = new ArrayList<>();
                

        if (id == null || id.isBlank()){
            System.out.println("请输入有效的设施ID");
        } else {
            if (inspectionHistory.isEmpty()){
                System.out.println("暂无检查记录");
            } else {
                
                for (InspectionRecord record : inspectionHistory){
                    if (record.getFacilityId().equals(id)){
                        records.add(record);
                    }
                }
            }
        }

        return records;
    }
}

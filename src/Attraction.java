
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public abstract class Attraction {
    private String name;
    private String identifier;
    private ArrayList<Visitor> waitingLine;
    private int maxBatchSize;
    private ArrayList<Visitor> servedHistory;
    private Staff operator;
    private int cycleCount;

    public Attraction(String name, String identifier, int maxBatchSize){
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("name不能为空，或者为空");
        }
        if (identifier == null || identifier.isBlank()){
            throw new IllegalArgumentException("identifier不能为空，或者为空");
        }
        if (maxBatchSize <= 0){
            throw new IllegalArgumentException("MAx batch size必须大于0");
        }
        this.name = name;
        this.identifier = identifier;
        this.waitingLine = new ArrayList<>();
        this.maxBatchSize = maxBatchSize;
        this.servedHistory = new ArrayList<>();
    }

    public void addVisitor(Visitor visitor){
        if (visitor == null) {
            System.out.println("Cannot add a null visitor.");
            return;
        }
        if (waitingLine.contains(visitor)){
            System.out.println("该游客已在队伍中");
            return;
        }
        waitingLine.add(visitor);
        System.out.println("ID: " + visitor.getId() + " name: " + visitor.getName() + " 已成功加入排队序列！");
    }

    // 删除队首游客
    public Visitor removeNextVisitor(){
        if (waitingLine.isEmpty()){
            System.out.println("现在没人排队");
            return null;
        } else {
            Visitor temp = waitingLine.get(0);
            waitingLine.remove(0); 
            System.out.println("ID: " + temp.getId() + " name: " + temp.getName() + " 已成功移除！");
            return temp;
        }
    }

    public void displayWaitingLine(){
        if (waitingLine.isEmpty()){
            System.out.println("现在没人排队");
            return;
        } else {
            System.out.println("===当前排队的游客===");
            for (Visitor visitor: waitingLine){
                System.out.println("ID: " + visitor.getId() + " | Name: " + visitor.getName());
            }
        }
    }

    public String getName(){
        return name;
    }

    public String getIdentifier(){
        return identifier;
    }

    public int getMaxBatchSize(){
        return maxBatchSize;
    }

    public Staff getOperator(){
        return operator;
    }

    // cycleCount 的getter方法
    public int getCycleCount(){
        return cycleCount;
    }

    // waitingLine的getter方法
    public ArrayList<Visitor> getWaitingLine(){
        return waitingLine;
    }

    public void setOperator(Staff operator){
        if (operator != null){
            this.operator = operator;
            System.out.println("工作人员 ID: " + operator.getId() + " | " + "Name: " + operator.getName() + " 已成功分配");
        } else {
            this.operator = null;
            System.out.println("工作人员分配已解除");
        }
        
    }

    public void addToServedHistory(Visitor visitor){
        if (visitor == null){
            System.out.println("visitor 为空，请重新输入");
            return;
        } else {
            servedHistory.add(visitor);
            System.out.println("游客： ID：" + visitor.getId() + " Name: " + visitor.getName() + " 已成功加入服务历史记录");
        }
    }

    public boolean hasServedVisitor(Visitor visitor){
        if (visitor == null){
            System.out.println("visitor为空，请重新输入");
            return false;
        }
        if (servedHistory.contains(visitor)){
            System.out.println("该游客曾经接受过此项目的服务。");
            return true;
        } else {
            System.out.println("该游客尚无此项目的服务记录。");
            return false;
        }
    }

    public int getServedHistoryCount(){
        System.out.println("该项目服务记录数量为 " + servedHistory.size());
        return servedHistory.size();
    }

    // 显示历史服务记录
    public void  displayServedHistory(){
        if (servedHistory.isEmpty()){
            System.out.println("该项目暂时还未服务过游客。");
            return;
        }
        for (Visitor visitor : servedHistory){
            System.out.println("ID: " + visitor.getId() + " | Name: " + visitor.getName());
        }

    }

    // 复制 servedHistory 中的记录到新列表，避免排序改变原始历史记录的顺序
    // 并对新列表依据年龄进行排序
    public void displayServedHistoryByAge(){
        ArrayList<Visitor> sortedHistory = new ArrayList<>(servedHistory);
        if (sortedHistory.isEmpty()){
            System.out.println("暂时还未服务过游客");
            return;
        }
        Collections.sort(sortedHistory);
        for (Visitor visitor : sortedHistory){
            System.out.println("ID: " + visitor.getId() + " | Name: " + visitor.getName() + " | Age: " + visitor.getAge());
        }
    }

    // 复制 servedHistory 中的记录到新列表，避免排序改变原始历史记录的顺序
    // 并对新列表依据姓名、年龄进行排序
    public void displayServedHistoryByName(){
        ArrayList<Visitor> sortArrayList = new ArrayList<>(servedHistory);
        
        if (sortArrayList.isEmpty()){
            System.out.println("暂时还未服务过游客");
            return;
        } else {
            Collections.sort(sortArrayList, 
                new Comparator<Visitor>(){
                    @Override
                    public int compare(Visitor v1, Visitor v2){
                        int nameResult = v1.getName().compareTo(v2.getName());
                        if (nameResult == 0){
                        return Integer.compare(v1.getAge(), v2.getAge());
                    }

                    return nameResult;
                }
                }
            );
            for (Visitor visitor : sortArrayList){
                System.out.println("ID: " + visitor.getId() + " | Name: " + visitor.getName() + " | Age: " + visitor.getAge());
        }
        }
        
    }

    // 声明运行周期方法，这是个抽象方法
    public abstract void runCycle();

    // 计算运行的次数
    protected void processServiceCycle(){
        int serviceCount = Math.min(maxBatchSize, waitingLine.size());
        int servedCount = serviceCount;
        if (serviceCount == 0){
            System.out.println("本轮没有游客接受服务");
        } else {
            System.out.print("本轮服务游客： ");
            while (serviceCount != 0){
                Visitor temp = removeNextVisitor();
                addToServedHistory(temp);
                if (serviceCount == 1){
                    System.out.print(temp);
                } else {
                    System.out.print(temp + ", ");
                }
                serviceCount --;
            }
            
        }
        cycleCount ++;
        System.out.println("本轮服务人数： " + servedCount);
        System.out.println("累计运行次数： " + getCycleCount());
    }
}

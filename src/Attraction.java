
import java.util.ArrayList;

public abstract class Attraction {
    private String name;
    private String identifier;
    private ArrayList<Visitor> waitingLine;
    private int maxBatchSize;
    private ArrayList<Visitor> servedHistory;
    private Staff operator;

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

    public void setOperator(Staff operator){
        this.operator = operator;
    }
}

public class Ride extends Attraction implements Inspection{
    private boolean closedForInspection;
    private boolean safetyEquipmentWorking;
    private boolean equipmentWorking;

    public Ride(String name, String identifier, int maxBatchSize){
        super(name, identifier, maxBatchSize);
    }
    
    // 设施状态的getter方法
    public boolean isClosedForInspection(){
        return closedForInspection;
    }

    public boolean isSafetyEquipmentWorking(){
        return safetyEquipmentWorking;
    }

    public boolean isEquipmentWorking(){
        return equipmentWorking;
    }

    // 设施状态的setter方法
    public void setClosedForInspection(boolean closedForInspection){
        this.closedForInspection = closedForInspection;
    }

    // 安全装置setter方法
    public void setSafetyEquipmentWorking(boolean safetyEquipmentWorking){
        this.safetyEquipmentWorking = safetyEquipmentWorking;
    }

    // 设备状态 setter 方法
    public void setEquipmentWorking(boolean equipmentWorking){
        this.equipmentWorking = equipmentWorking;
    }

    // 重写运行周期方法
    @Override
    public void runCycle(){
        // 判断是否有操作员
        Staff operator = getOperator();
        if (operator == null){
            System.out.println("没有工作人员无法运行");
            return;
        }

        // 判断等待队伍是否为空
        if (this.getWaitingLine().isEmpty()){
            System.out.println("没有游客排队，Ride 无法运行");
            return;
        }

        // 判断状态，看游乐设施是否因为检查处于关闭状态
        if (closedForInspection){
            System.out.println("目前设施处于检查状态，无法运行");
            return;
        }

        processServiceCycle();
    }

    // 重写检查方法
    @Override
    public boolean inspect(){
        boolean passed = safetyEquipmentWorking && equipmentWorking;

        setClosedForInspection(!passed);

        return passed;
    }
}

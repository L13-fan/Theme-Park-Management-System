public class Show extends Attraction{
    public Show(String name, String identifier, int maxBatchSize){
        super(name, identifier, maxBatchSize);
    }

    // 重写运行周期方法
    @Override
    public void runCycle(){
        if (getOperator() == null){
            System.out.println("没有工作人员无法运行");
            return;
        } else {
            processServiceCycle();
        }
    }
}

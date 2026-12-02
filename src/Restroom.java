public class Restroom extends ParkFacility implements Inspection{
    private boolean isClean;
    private boolean isSuppliesAvailable;

    public Restroom(String name, String identifier, String location, boolean isClean, boolean isSuppliesAvailable){
        super(name, identifier, location);
        this.isClean = isClean;
        this.isSuppliesAvailable = isSuppliesAvailable;
    }

    // isclean的setter方法
    public void setIsclean(boolean isClean){
        this.isClean = isClean;
    }

    // isSuppliesAvailable的setter方法
    public void setIsSuppliesAvailable(boolean isSuppliesAvailable){
        this.isSuppliesAvailable = isSuppliesAvailable;
    }

    // 重写检查方法
    @Override
    public boolean inspect(){
        boolean passed = isClean && isSuppliesAvailable;
        return passed;
    }
}

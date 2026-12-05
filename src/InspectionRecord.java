public class InspectionRecord {
    private String facilityId;
    private String facilityName;
    private boolean passed;

    public InspectionRecord(String facilityId, String facilityName, boolean passed){
        this.facilityId = facilityId;
        this.facilityName = facilityName;
        this.passed = passed;
    }

    // facilityId 的getter方法
    public String getFacilityId(){
        return facilityId;
    }

    // facilityName 的getter方法
    public String getFacilityName(){
        return facilityName;
    }

    // passed 的getter方法
    public boolean getPassed(){
        return passed;
    }

    // passed 的setter方法
    public void setPassed(boolean pass){
        this.passed = pass;
    }

    // 重写toString 方法
    @Override
    public String toString(){
        return "Facility ID: " + facilityId + " | " 
                + "Facility Name: " + facilityName + " | "
                + "Inspection Result: " + (passed ? "Passed" : "Failed");
    }
}

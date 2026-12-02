public abstract class ParkFacility extends ParkComponent{
    private String location;

    public ParkFacility(String name, String identifier, String location){
        super(name, identifier);
        if (location == null || location.isBlank()){
            throw new IllegalArgumentException("location不能为空，或者为空");
        }
        this.location = location;
    }

    // location的getter方法
    public String getLocation(){
        return location;
    }
}

public class ParkComponent {
    private String name;
    private String identifier;

    public ParkComponent(String name, String identifier){
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("name不能为空，或者为空");
        }
        if (identifier == null || identifier.isBlank()){
            throw new IllegalArgumentException("identifier不能为空，或者为空");
        }
        this.name = name;
        this.identifier = identifier;
    }

    // name 的getter方法
    public String getName(){
        return name;
    }

    // identifier 的getter方法
    public String getIdentifier(){
        return identifier;
    }
}

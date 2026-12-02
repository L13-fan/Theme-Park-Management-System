
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class ThemeParkManager {
    private HashMap<String, Attraction> attractions;
    private HashSet<Visitor> uniqueVisitors;
    private ArrayList<Inspection> inspectionTargets;

    // 构造方法，初始化HashMap和HashSet
    public ThemeParkManager(){
        this.attractions = new HashMap<>();
        this.uniqueVisitors = new HashSet<>();
        inspectionTargets = new ArrayList<>();
    }

    // 添加设施对象方法
    public void addAttraction(Attraction attraction){
        // 检查传入的attraction是否为null
        if (attraction == null){
            System.out.println("attraction为null，请重新输入有效值");
            return;
        }
        // 检查这个 ID 是否已经存在
        if (attractions.containsKey(attraction.getIdentifier())){
            System.out.println("这个游乐设施已存在，请勿重复输入");
            return;
        }
        attractions.put(attraction.getIdentifier(),attraction);
        System.out.println("ID: " + attraction.getIdentifier() + " | " + attraction.getName());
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


}

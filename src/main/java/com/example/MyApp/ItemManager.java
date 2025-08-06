import java.util.*;
import java.util.stream.Collectors;
@Service // <-- 添加这个注解！
public class ItemManager {
    private final List<Clothing> clothes = new ArrayList<>();
    private final List<Food> foods = new ArrayList<>();
    private final List<GeneralItem> generalItems = new ArrayList<>();
    private final List<TravelLog> travelLogs = new ArrayList<>();
    private final List<Anniversary> anniversaries = new ArrayList<>();
    private final List<Outfit> predefinedOutfits = new ArrayList<>();

    // --- 通用添加方法 ---
    public void add(Item item) {
        if (item instanceof Clothing) clothes.add((Clothing) item);
        else if (item instanceof Food) foods.add((Food) item);
        else if (item instanceof GeneralItem) generalItems.add((GeneralItem) item);
        else System.out.println("未知物品类型");
    }
    
    public void add(TravelLog log) { travelLogs.add(log); }
    public void add(Anniversary anniversary) { anniversaries.add(anniversary); }

    // --- 通用删除方法 (通过ID) ---
    public boolean removeItem(String id) {
        return clothes.removeIf(item -> item.getId().equals(id)) ||
               foods.removeIf(item -> item.getId().equals(id)) ||
               generalItems.removeIf(item -> item.getId().equals(id));
    }
    
    // --- 物品清单打印 ---
    public void printAllItems() {
        System.out.println("\n======= 所有衣物 =======");
        clothes.forEach(System.out::println);
        System.out.println("\n======= 所有食物 =======");
        foods.forEach(System.out::println);
        System.out.println("\n======= 所有通用物品 =======");
        generalItems.forEach(System.out::println);
    }
    
    // --- 搭配功能 ---
    public void createPredefinedOutfit(Outfit outfit) {
        predefinedOutfits.add(outfit);
        System.out.println("已创建新的既定搭配: '" + outfit.toString().split("\n")[0] + "'");
    }
    
    public void showPredefinedOutfits() {
        System.out.println("\n======= 所有既定搭配 =======");
        predefinedOutfits.forEach(System.out::println);
    }

    public void suggestRandomOutfit(boolean includeFood) {
        System.out.println("\n======= 自由搭配推荐 =======");
        if (clothes.isEmpty()) {
            System.out.println("衣柜是空的，无法搭配！");
            return;
        }
        Collections.shuffle(clothes);
        Clothing top = clothes.stream().filter(c -> c.getName().contains("T恤") || c.getName().contains("衬衫")).findFirst().orElse(null);
        Clothing bottom = clothes.stream().filter(c -> c.getName().contains("裤")).findFirst().orElse(null);
        Clothing shoes = clothes.stream().filter(c -> c.getType() == Clothing.ClothingType.鞋子).findFirst().orElse(null);
        
        System.out.println("为您随机搭配一套：");
        if (top != null) System.out.println(" - 上衣: " + top.getName());
        if (bottom != null) System.out.println(" - 하의: " + bottom.getName());
        if (shoes != null) System.out.println(" - 鞋子: " + shoes.getName());

        if (includeFood && !foods.isEmpty()) {
            Collections.shuffle(foods);
            System.out.println(" - 搭配食物: " + foods.get(0).getName());
        }
    }

    // --- 旅行和纪念日功能 ---
    public void showAllTravelLogs() {
        System.out.println("\n======= 我的旅行足迹 =======");
        travelLogs.stream()
            .sorted(Comparator.comparing(TravelLog::getStartDate).reversed()) // 按开始日期倒序
            .forEach(System.out::println);
    }

    public void showAllAnniversaries() {
        System.out.println("\n======= 重要纪念日提醒 =======");
        anniversaries.stream()
            .sorted(Comparator.comparingLong(Anniversary::getDaysUntilNext)) // 按剩余天数升序
            .forEach(System.out::println);
    }
}
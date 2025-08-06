public class GeneralItem extends Item {
    private String location; // 物品存放位置

    public GeneralItem(String name, String description, String location) {
        super(name, description);
        this.location = location;
    }

    @Override
    public String toString() {
        return "通用物品 [" + super.toString() + ", 存放位置: '" + location + '\'' + ']';
    }
}
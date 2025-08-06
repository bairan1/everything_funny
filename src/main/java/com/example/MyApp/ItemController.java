import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ItemController {

    @Autowired // 自动将 ItemManager 实例注入进来
    private ItemManager itemManager;

    @GetMapping("/") // 当用户访问网站根目录 (例如 "http://xxx.com/") 时
    public String showDashboard(Model model) {
        // 1. 从 ItemManager 获取数据
        List<Clothing> clothes = itemManager.getAllClothes();
        List<Food> foods = itemManager.getAllFoods();

        // 2. 将数据放入一个名为 "model" 的容器，准备传递给 HTML 页面
        model.addAttribute("clothesList", clothes);
        model.addAttribute("foodsList", foods);
        
        // 3. 返回 HTML 页面的名字 ("dashboard.html")
        return "dashboard"; 
    }
}
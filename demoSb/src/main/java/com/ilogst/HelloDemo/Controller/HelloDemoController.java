package com.ilogst.HelloDemo.Controller;

import com.ilogst.HelloDemo.domain.MachineHis;
import com.ilogst.HelloDemo.service.IHelloDemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class HelloDemoController {
    @Autowired
    private IHelloDemoService helloDemoService;

    /**
     * 画面初期表示処理
     * @param model
     * @return
     */
    @RequestMapping("/HelloDemo/load")
    public String loadup(Model model) {


        model.addAttribute("title", "IDEA Thymeleaf");
        model.addAttribute("message", "画面初期化");

        model.addAttribute("items", Arrays.asList("", "", ""));
        return "/HelloDemo/Hello_page";
    }

    /**
     * 画面検索処理
     * @param model
     * @return
     */
    @RequestMapping("/HelloDemo/search")
    public String searche(Model model) {

        List<MachineHis> list = new ArrayList<MachineHis>();
        MachineHis condition = new MachineHis();
        condition.setTocPackageNo("123456");
        list = helloDemoService.selectTocHis(condition);

        model.addAttribute("title", "IDEA Thymeleaf");
        model.addAttribute("message", "検索結果");
        if (list != null && list.size() > 0) {

//            while  (list.size() >0) {
//                String name = "myname " + (list.size() + 1);
//                list.add(new MachineHis());
//            }
            String unames ="";
            for (int i = 0; i < list.size(); i++) {
                String name = list.get(i).getTocPackageNo();
                unames += name + ", ";
            }

            model.addAttribute("items", Arrays.asList(unames.split(", ")));
        } else {
            model.addAttribute("items", Arrays.asList("No Data"));
        }

        //model.addAttribute("items", Arrays.asList("myname 1", "Item 2", "Item 3"));
        return "/HelloDemo/Hello_page";
    }
}

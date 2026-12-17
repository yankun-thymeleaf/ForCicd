package com.ilogst.HelloDemo.Controller;

import com.ilogst.HelloDemo.domain.MachineHis;
import com.ilogst.HelloDemo.service.IHelloDemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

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
        setLoad(model);

//        model.addAttribute("title", "IDEA Thymeleaf");
//        model.addAttribute("message", "指定した条件で検索することができます。");

        //model.addAttribute("items", Arrays.asList("", "", ""));
        return "/HelloDemo/Hello_page";
    }

    /**
     * 画面検索処理
     * @param model
     * @return
     */
    @RequestMapping("/HelloDemo/search")
    public String searche(@RequestParam("column") String column, @RequestParam("tableName") String tableName, Model model) {
        setLoad(model);
        //model.addAttribute("title", "IDEA Thymeleaf");
        model.addAttribute("message", "指定条件より検索結果");

        System.out.println("searchcolumn: " + column);
        System.out.println("searchTableName: " + tableName);

        doSetSearchResult(column, tableName, model);

        //model.addAttribute("items", Arrays.asList("myname 1", "Item 2", "Item 3"));
        return "/HelloDemo/Hello_page";
    }

    /**
     * 画面初期表示処理
     * @param model
     * @return
     */
    @RequestMapping("/HelloDemo/submit")
    public String submit(@ModelAttribute MachineHis machineHis, Model model) {
        setLoad(model);
        //model.addAttribute("title", "IDEA Thymeleaf");
        model.addAttribute("message", "submit処理");

        String column = machineHis.getColumn();
        String tableName = machineHis.getTableName();

        System.out.println("submitcolumn: " + column);
        System.out.println("submittableName: " + tableName);

        doSetSearchResult(column, tableName, model);

        //model.addAttribute("items", Arrays.asList("", "", ""));
        return "/HelloDemo/Hello_page";
    }

    /**
     * 画面初期表示処理
     * @param model
     */
    protected void setLoad(Model model) {
        model.addAttribute("title", "IDEA Thymeleaf");
        model.addAttribute("message", "指定した条件で検索することができます。");
    }

    /**
     *
     *
     * @param column
     * @param tableName
     * @param model
     */
    protected void doSetSearchResult(String column, String tableName, Model model) {
        List<MachineHis> list = new ArrayList<MachineHis>();
        MachineHis condition = new MachineHis();
        condition.setTocPackageNo("123456");
        condition.setColumn(column +" as name");
        condition.setTableName("mysql." + tableName);
        list = helloDemoService.selectTocHis(condition);

        if(list == null || list.isEmpty()){
            model.addAttribute("items", Arrays.asList("該当データがありません"));
        }else{
            model.addAttribute("items", Arrays.asList(list.get(0).getColumn().split(", ")));
        }
    }
}

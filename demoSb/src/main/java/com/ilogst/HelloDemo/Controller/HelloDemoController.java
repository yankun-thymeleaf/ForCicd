package com.ilogst.HelloDemo.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import java.util.Arrays;

@Controller
public class HelloDemoController {

    @RequestMapping("/HelloDemo/home")
    public String index(Model model) {
        model.addAttribute("title", "IDEA Thymeleaf");
        model.addAttribute("message", "Hello ");
        model.addAttribute("items", Arrays.asList("myname 1", "Item 2", "Item 3"));
        return "/HelloDemo/Hello_page";
    }
}

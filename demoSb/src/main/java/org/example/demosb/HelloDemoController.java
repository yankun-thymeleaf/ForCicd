package org.example.demosb;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import java.util.Arrays;

@Controller
public class HelloDemoController {

    @RequestMapping("/home")
    public String index(Model model) {
        model.addAttribute("title", "IDEA Thymeleaf sample");
        model.addAttribute("message", "Hello Thymeleaf");
        model.addAttribute("items", Arrays.asList("myname 1", "Item 2", "Item 3"));
        return "Hello_page";
    }
}

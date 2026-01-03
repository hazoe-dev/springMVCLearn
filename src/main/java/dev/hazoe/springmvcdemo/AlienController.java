package dev.hazoe.springmvcdemo;


import dev.hazoe.springmvcdemo.model.Alien;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class AlienController {
    @RequestMapping("")
    public String home() {
        return "index";
    }

    @RequestMapping("showAlien")
    public ModelAndView show(@RequestParam("id") int id,
                             @RequestParam("name") String name,
                             @RequestParam("mark") int mark,
                             ModelAndView modelAndView) {
        Alien alien = new Alien();
        alien.setId(id);
        alien.setName(name);
        alien.setMark(mark);

        modelAndView.addObject("alien", alien);

        modelAndView.setViewName("result");
        return modelAndView;
    }

    //ModelAttribute auto map properties of alien to alien obj
    //and set it to a variable for jsp accessing
    @RequestMapping("addAlien")
    public String add(Alien alien) {
        return "result";
    }


    //modelAttribute can define a variable for view from a method
    @ModelAttribute("course")
    public String getCourse() {
        return "java";
    }

}

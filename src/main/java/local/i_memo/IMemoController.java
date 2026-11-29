package local.i_memo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class IMemoController {

    @Autowired
    private IMemoService iMemoService;

    @ModelAttribute("form")
    IMemoForm setUpForm() {
        return new IMemoForm();
    }

    @GetMapping(value = "index")
    String showIndex(@ModelAttribute("form") IMemoForm form, Model model) {
        iMemoService.showIndex(form, model);
        return "top";
    }

    @GetMapping(value = "select/{num}")
    String select(@PathVariable("num") Integer num, @ModelAttribute("form") IMemoForm form, Model model) {
        form.setNum(num);
        iMemoService.select(form, model);
        return "top";
    }

    @PostMapping(value = "save")
    String save(@Validated @ModelAttribute("form") IMemoForm form, BindingResult result, Model model) {
        iMemoService.save(form, result, model);
        iMemoService.showIndex(form, model);
        return "top";
    }

    @GetMapping(value = "delete/{num}")
    String delete(@PathVariable("num") Integer num, @ModelAttribute("form") IMemoForm form, Model model) {
        form.setNum(num);
        iMemoService.delete(form, model);
        iMemoService.showIndex(form, model);
        return "top";
    }
}

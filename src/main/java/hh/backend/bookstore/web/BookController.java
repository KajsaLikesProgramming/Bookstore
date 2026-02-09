package hh.backend.bookstore.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
public class BookController {

    @GetMapping("/index")
    public String bookStoreMainPage() {
        return "This is the bookstore's mainpage.";
    }
}

package com.example.demo;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class Controller {
@GetMapping("books/names")
    public List<String> books(){
        return Arrays.asList("English",
                "Arabic",
                "Islamic",
                "Mathematics",
                "Since",
                "Information Technology"
        );
    }
@GetMapping("books/data")
    public List<Book> booksData(){
    return Arrays.asList(
            new Book("Arabic","Sara","AR-1"),
            new Book("Islamic","Khalid","IS-1"),
            new Book("Mathematics","Hamad","MA-1"),
            new Book("Since","Ali","SI-1"),
            new Book("Information Technology","Omar","IT-1")
    );
    }

    @GetMapping("greet")
    public String greeting(@RequestParam String input){
    return "HI " + input;
    }
}

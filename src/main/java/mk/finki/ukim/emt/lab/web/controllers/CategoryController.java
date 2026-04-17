package mk.finki.ukim.emt.lab.web.controllers;

import mk.finki.ukim.emt.lab.model.enumerations.Category;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class CategoryController {

    @GetMapping("/api/categories")
    public List<String> findAll(){
        return Arrays.stream(Category.values())
                .map((Enum::name))
                .collect(Collectors.toList());
    }
}

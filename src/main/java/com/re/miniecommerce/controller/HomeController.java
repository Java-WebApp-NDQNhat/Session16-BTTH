package com.re.miniecommerce.controller;

import com.re.miniecommerce.dto.ProductSearchCriteria;
import com.re.miniecommerce.service.CategoryService;
import com.re.miniecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/")
public class HomeController {
    private final ProductService productService;
    private final CategoryService categoryService;

    @GetMapping
    public String index(@ModelAttribute("criteria") ProductSearchCriteria criteria,
                        @RequestParam(defaultValue = "0") int page,
                        Model model) {
        model.addAttribute("pageData", productService.search(criteria, PageRequest.of(page, 8, Sort.by("name").ascending())));
        model.addAttribute("categories", categoryService.findAll());
        return "index";
    }
}



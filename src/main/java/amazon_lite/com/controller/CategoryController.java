package amazon_lite.com.controller;


import amazon_lite.com.model.Category;
import amazon_lite.com.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }


    //public users and admin can access;
    @GetMapping
    public List<Category> getCategories(){
        return categoryService.getCategories();
    }

    @GetMapping("/id")
    public Category getCategory(@PathVariable Integer id){
        return categoryService.getCategoryById(id);
    }


    //admin only
    @PostMapping
    public Category createCategory(@RequestBody Category category){
        return categoryService.createCategory(category);
    }

    @DeleteMapping("/id")
    public void deleteCategory(@PathVariable Integer id){
        categoryService.deleteCategory(id);
    }

}

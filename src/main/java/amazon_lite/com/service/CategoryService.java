package amazon_lite.com.service;


import amazon_lite.com.model.Category;
import amazon_lite.com.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(Category category){
        return categoryRepository.save(category);
    }

    public List<Category> getCategories(){
        return categoryRepository.findAll();
    }

    public Category getCategoryById(int id){
            return categoryRepository.findById(id)
                    .orElseThrow(()-> new RuntimeException("Category Not Found"));
    }

    public void deleteCategory(int id){
        categoryRepository.deleteById(id);
    }

}

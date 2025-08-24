package ra.session04.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.session04.model.entity.Category;
import ra.session04.repository.CategoryRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Category findById(long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Category not found"));
    }

    public Category addCategory(Category category) {
        return categoryRepository.save(category);
    }

    public Category updateCategory(Category categoryUpdate, Long id) {
        Category oldCategory = findById(id);
        oldCategory.setCategoryName(categoryUpdate.getCategoryName());
        oldCategory.setDescription(categoryUpdate.getDescription());
        return categoryRepository.save(oldCategory);
    }

    public String deleteCategory(Long id) {
        Category category = findById(id);
        if (category != null) {
            categoryRepository.delete(category);
            return "Category deleted";
        }
        return "Category not found";
    }
}

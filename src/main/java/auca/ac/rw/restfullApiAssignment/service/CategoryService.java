package auca.ac.rw.restfullApiAssignment.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.restfullApiAssignment.modal.ecommerce.Category;
import auca.ac.rw.restfullApiAssignment.repository.CategoryRepository;

@Service
public class CategoryService {
    
    @Autowired
    private CategoryRepository categoryRepository;

    public String addNewCategory(Category category) {
        Optional<Category> existCategory = categoryRepository.findById(category.getId());
        if(existCategory.isPresent()) {
            return "Category with id " + category.getId() + " already exists";
        }
        categoryRepository.save(category);
        return "Category added successfully";
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    public Optional<Category> updateCategory(Long id, Category category) {
        Optional<Category> existingCategory = categoryRepository.findById(id);
        if(existingCategory.isPresent()) {
            Category updatedCategory = existingCategory.get();
            updatedCategory.setName(category.getName());
            updatedCategory.setDescription(category.getDescription());
            return Optional.of(categoryRepository.save(updatedCategory));
        }
        return Optional.empty();
    }

    public boolean deleteCategory(Long id) {
        if(categoryRepository.existsById(id)) {
            categoryRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

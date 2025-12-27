package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

    @Autowired
    private GrievanceCategoryRepository categoryRepository;

    @Override
    public GrievanceCategory addCategory(GrievanceCategory category) {
        return categoryRepository.save(category);
    }

    @Override
    public List<GrievanceCategory> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public GrievanceCategory getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    @Override
    public GrievanceCategory updateCategory(Long id, GrievanceCategory category) {
        GrievanceCategory existing = getCategoryById(id);
        existing.setCategoryName(category.getCategoryName());
        existing.setDescription(category.getDescription());
        return categoryRepository.save(existing);
    }

    @Override
    public List<GrievanceCategory> searchCategories(String keyword) {
        return categoryRepository.findByCategoryNameContainingIgnoreCase(keyword);
    }
}










// package com.examly.springapp.service;

// import java.util.List;
// import java.util.stream.Collectors;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import com.examly.springapp.model.GrievanceCategory;
// import com.examly.springapp.repository.GrievanceCategoryRepository;

// @Service
// public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

//     @Autowired
//     private GrievanceCategoryRepository grievanceCategoryRepository;

//     @Override
//     public GrievanceCategory addCategory(GrievanceCategory category) {
//         return grievanceCategoryRepository.save(category);
//     }

//     @Override
//     public List<GrievanceCategory> getAllCategories() {
//         return grievanceCategoryRepository.findAll();
//     }

//     @Override
//     public GrievanceCategory getCategoryById(Long id) {
//         return grievanceCategoryRepository.findById(id).orElse(null);
//     }

//     @Override
//     public GrievanceCategory updateCategory(Long id, GrievanceCategory category) {
//         category.setCategoryId(id);
//         return grievanceCategoryRepository.save(category);
//     }

//     @Override
//     public List<GrievanceCategory> searchCategories(String keyword) {
//         return grievanceCategoryRepository.findAll()
//                 .stream()
//                 .filter(c -> c.getCategoryName().toLowerCase()
//                         .contains(keyword.toLowerCase()))
//                 .collect(Collectors.toList());
//     }
// }

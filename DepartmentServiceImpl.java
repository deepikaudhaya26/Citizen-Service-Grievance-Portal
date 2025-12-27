package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }

    @Override
    public Department updateDepartment(Long id, Department department) {
        Department existing = getDepartmentById(id);
        existing.setDepartmentName(department.getDepartmentName());
        existing.setContactEmail(department.getContactEmail());
        existing.setContactPhone(department.getContactPhone());
        return departmentRepository.save(existing);
    }

    @Override
    public Page<Department> getDepartmentsWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("departmentId").ascending());
        return departmentRepository.findAll(pageable);
    }
}




// package com.examly.springapp.service;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.Pageable;
// import org.springframework.stereotype.Service;

// import com.examly.springapp.model.Department;
// import com.examly.springapp.repository.DepartmentRepository;

// @Service
// public class DepartmentServiceImpl implements DepartmentService {

//     @Autowired
//     private DepartmentRepository departmentRepository;

//     @Override
//     public Department addDepartment(Department department) {
//         return departmentRepository.save(department);
//     }

//     @Override
//     public List<Department> getAllDepartments() {
//         return departmentRepository.findAll();
//     }

//     @Override
//     public Department getDepartmentById(Long id) {
//         return departmentRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Department not found"));
//     }

//     @Override
//     public Department updateDepartment(Long id, Department department) {
//         Department existing = getDepartmentById(id);
//         existing.setDepartmentName(department.getDepartmentName());
//         existing.setContactEmail(department.getContactEmail());
//         existing.setContactPhone(department.getContactPhone());
//         return departmentRepository.save(existing);
//     }

//     @Override
//     public void deleteDepartment(Long id) {
//         departmentRepository.deleteById(id);
//     }

//     @Override
//     public Page<Department> getDepartmentsWithPagination(Pageable pageable) {
//         return departmentRepository.findAll(pageable);
//     }
// }

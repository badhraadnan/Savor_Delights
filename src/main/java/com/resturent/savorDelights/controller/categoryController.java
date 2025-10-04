package com.resturent.savorDelights.controller;

import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.categoryDTO;
import com.resturent.savorDelights.service.categoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/savor/delights/category")
public class categoryController {

    @Autowired
    private categoryService service;

    @PostMapping("/")
    public ResponseModel saveCategory(@RequestBody categoryDTO categoryDTO){
        return service.saveCategory(categoryDTO);
    }

    @GetMapping("/")
    public ResponseModel getAllCategory(){
        return service.getAllCategory();
    }

    @PutMapping("/")
    public ResponseModel updateCategory(@RequestBody categoryDTO categoryDto){
        return  service.updateCategory(categoryDto);
    }

    @GetMapping("/{id}")
    public ResponseModel getCategory(@PathVariable long id){
        return service.getCategory(id);
    }

    @PatchMapping("/{id}")
    public ResponseModel blockCategory(@PathVariable long id){
        return service.blockCategory(id);
    }

    @DeleteMapping("/{id}")
    public ResponseModel deleteCategory(@PathVariable long id){
        return service.deleteCategory(id);
    }
}

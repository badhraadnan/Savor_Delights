package com.resturent.savorDelights.service;

import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.categoryDTO;

public interface categoryService {
    ResponseModel saveCategory(categoryDTO categoryDTO);
    ResponseModel getAllCategory();
    ResponseModel getCategory(long id);
    ResponseModel updateCategory(categoryDTO categoryDto);
    ResponseModel blockCategory(long id);
    ResponseModel deleteCategory(long id);
}

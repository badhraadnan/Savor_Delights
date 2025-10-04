package com.resturent.savorDelights.service.IMPL;

import com.resturent.savorDelights.Enum.Status;
import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.categoryDTO;
import com.resturent.savorDelights.entity.Category;
import com.resturent.savorDelights.repo.categoryRepo;
import com.resturent.savorDelights.service.categoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class categoryIMPL implements categoryService {

    @Autowired
    private categoryRepo categoryRepo;

    @Override
    public ResponseModel saveCategory(categoryDTO categoryDTO) {
        Optional<Category> existCategory = categoryRepo.findByName(categoryDTO.getName());

        if (existCategory.isPresent()){
            return new ResponseModel(HttpStatus.NOT_FOUND,null,"Category Already Exist");
        }else {
            Category category= categoryDTO.toEntity(categoryDTO);
            Category saveCategory = categoryRepo.save(category);
            return new ResponseModel(HttpStatus.OK,categoryDTO.toDto(saveCategory),"Category Saved");
        }
    }

    // Select All Category
    @Override
    public ResponseModel getAllCategory() {
        try {
            List<Category> categories = categoryRepo.findAllByStatus(Status.ACTIVE);
            List<categoryDTO> dto = categories.stream()
                    .map(categoryDTO::toDto)
                    .toList();

            return new ResponseModel(HttpStatus.OK, dto, "Success");

        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "Something went wrong: " + e.getMessage());
        }
    }

//     Update Category
    @Override
    public ResponseModel updateCategory(categoryDTO categoryDto) {
        try {
            Optional<Category> existCategory = categoryRepo.findByCatIdAndStatus(categoryDto.getCatId(), Status.ACTIVE);
            Optional<Category> exist = categoryRepo.findByName(categoryDto.getName());
            if (existCategory.isPresent() && exist.isEmpty()) {

                    Category category = existCategory.get();
                    category.setName(categoryDto.getName());
                    category.setUpdatedAt(LocalDateTime.now());
                    Category saveCategory = categoryRepo.save(category);
                    return new ResponseModel(HttpStatus.OK, categoryDto.toDto(saveCategory), "Success");

                } else {
                    return new ResponseModel(HttpStatus.NOT_FOUND, null, "Category Name already exist");
                }
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "Something went wrong: ");
        }
    }



    // Select Category By Id
    @Override
    public ResponseModel getCategory(long id) {
        try {
            Optional<Category> category = categoryRepo.findByCatIdAndStatus(id, Status.ACTIVE);
            if (category.isPresent()) {
                return new ResponseModel(HttpStatus.OK, categoryDTO.toDto(category.get()), "Success");
            } else {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "Category Not Found");
            }
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "Something went wrong: ");
        }
    }

    // Block Category
    @Override
    public ResponseModel blockCategory(long id) {
        try {
            Optional<Category> existCategory = categoryRepo.findById(id);
            if (existCategory.isPresent()) {
                Category category = existCategory.get();

                if (category.getStatus() == Status.ACTIVE) {
                    category.setStatus(Status.INACTIVE);
                }else {
                    category.setStatus(Status.ACTIVE);
                }

                Category save = categoryRepo.save(category);

                return new ResponseModel(HttpStatus.OK, categoryDTO.toDto(save), "Success");
            } else {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "Category Not Found");
            }
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "Something went wrong: " + e.getMessage());
        }
    }

    @Override
    public ResponseModel deleteCategory(long id) {

        try {
            Optional<Category> existCategory = categoryRepo.findById(id);
            if (existCategory.isPresent()) {
                categoryRepo.deleteById(id);
                return new ResponseModel(HttpStatus.OK, null, "Category Deleted");
            }else { return new ResponseModel(HttpStatus.NOT_FOUND,null,"Category Not Found");}
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR,null,"Category Not Deleted Due to some Error");
        }
    }


}

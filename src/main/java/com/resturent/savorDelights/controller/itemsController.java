package com.resturent.savorDelights.controller;

import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.itemsDTO;
import com.resturent.savorDelights.service.itemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/savor/delights/items")
public class itemsController {

    @Autowired
    private itemsService service;

    @PostMapping("/")
    public ResponseModel saveItems(@RequestBody itemsDTO itemsDto){
        return service.saveItems(itemsDto);
    }

    @GetMapping("/")
    public ResponseModel getItems(@RequestParam int pageNumber , @RequestParam int PageSize){
        Pageable pageable = PageRequest.of(pageNumber,PageSize);
        return service.getItems(pageable);
    }

    @PutMapping("/")
    public ResponseModel updateItems(@RequestBody itemsDTO itemsDTO){
        return service.updateItems(itemsDTO);
    }

    @PatchMapping("/{id}")
    public ResponseModel blockItems(@PathVariable long id){
        return service.blockItems(id);
    }

    @DeleteMapping("/{id}")
    public ResponseModel deleteItems(@PathVariable long id){
        return service.DeleteItems(id);
    }

    @GetMapping("/feed")
    public ResponseModel fetchFeed(){
        return service.CategoryWiseItems();
    }
}

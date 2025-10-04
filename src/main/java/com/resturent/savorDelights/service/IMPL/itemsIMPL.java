package com.resturent.savorDelights.service.IMPL;

import com.resturent.savorDelights.Enum.Status;
import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.ItemsFeedDTO;
import com.resturent.savorDelights.dto.itemsDTO;
import com.resturent.savorDelights.entity.Category;
import com.resturent.savorDelights.entity.Items;
import com.resturent.savorDelights.repo.categoryRepo;
import com.resturent.savorDelights.repo.itemsRepo;
import com.resturent.savorDelights.service.itemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class itemsIMPL implements itemsService {

    @Autowired
    private itemsRepo itemsRepo;

    @Autowired
    private categoryRepo categoryRepo;

    //Save Items
    @Override
    public ResponseModel saveItems(itemsDTO itemsDTO) {
        try {
            Optional<Category> existCategory = categoryRepo.findById(itemsDTO.getCatId());
            if (existCategory.isPresent()) {
                Items items = itemsDTO.toEntity(itemsDTO, existCategory.get());
                Items saveItems = itemsRepo.save(items);
                return new ResponseModel(HttpStatus.OK, itemsDTO.toDto(saveItems), "Item Saved");
            } else {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "Category Not Found");
            }
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "Items Not Saved Due to some ERROR");
        }
    }

    //Get Items
    @Override
    public ResponseModel getItems(Pageable pageable) {
        try {
            Page<Items> items = itemsRepo.findAllByStatus(Status.ACTIVE, pageable);
            if (items.isEmpty()) {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "items Not Found");
            } else {
                List<itemsDTO> dto = items.stream()
                        .map(itemsDTO::toDto)
                        .toList();
                return new ResponseModel(HttpStatus.OK,
                        dto,
                        "Success",
                        pageable.getPageNumber(),
                        pageable.getPageSize(),
                        items.getTotalElements(),
                        items.getTotalPages());
            }
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "Items Not Found Due to Some ERROR");
        }
    }

    //Update Items
    @Override
    public ResponseModel updateItems(itemsDTO itemsDTO) {
        try {
            Optional<Items> existItems = itemsRepo.findByItemIdAndStatus(itemsDTO.getItemId(), Status.ACTIVE);

            Category category = null;
            if (itemsDTO.getCatId() != null) {
                category = categoryRepo.findById(itemsDTO.getCatId()).orElse(null);
            }

            if (existItems.isPresent()) {
                Items items = existItems.get();
                itemsDTO.toUpdate(itemsDTO, items, category);
                Items saveItem = itemsRepo.save(items);
                return new ResponseModel(HttpStatus.OK, itemsDTO.toDto(saveItem), "Items Updated");
            } else {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "Items Not Found");
            }
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "Update Field Due to Some ERROR");
        }
    }

    //block Items
    @Override
    public ResponseModel blockItems(long id) {
        try {
            Optional<Items> existItems = itemsRepo.findById(id);
            if (existItems.isPresent()) {
                Items items = existItems.get();

                if (items.getStatus() == Status.ACTIVE) {
                    items.setStatus(Status.INACTIVE);
                } else {
                    items.setStatus(Status.ACTIVE);
                }
                itemsRepo.save(items);

                return new ResponseModel(HttpStatus.OK, null, "Items Block Success");
            } else {
                return new ResponseModel(HttpStatus.OK, null, "Items Block Field");
            }
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "Items Not Block Due to some ERROR");
        }

    }

    //Delete Items
    @Override
    public ResponseModel DeleteItems(long id) {
        try {
            Optional<Items> existItems = itemsRepo.findById(id);
            if (existItems.isPresent()) {
                itemsRepo.deleteById(existItems.get().getItemId());
                return new ResponseModel(HttpStatus.OK, null, "Item Deleted Success");
            } else {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "Items Not Found");
            }
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "Something Went to Wrong");
        }
    }

    @Override
    public ResponseModel CategoryWiseItems() {
        List<ItemsFeedDTO> feed = itemsRepo.fetchItemsFeed();
        return new ResponseModel(HttpStatus.OK, feed, "Success");
    }
}
package com.resturent.savorDelights.service;

import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.itemsDTO;
import org.springframework.data.domain.Pageable;

public interface itemsService {
    ResponseModel saveItems(itemsDTO itemsDTO);
    ResponseModel getItems(Pageable pageable);
    ResponseModel updateItems(itemsDTO itemsDTO);
    ResponseModel blockItems(long id);
    ResponseModel DeleteItems(long id);

    ResponseModel CategoryWiseItems();
}

package com.resturent.savorDelights.service;

import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.tableDTO;

import java.util.List;

public interface TableService {
    ResponseModel addTable(tableDTO tableDTO);
    ResponseModel getAllTables();
    ResponseModel getTablesByArea(String area);
    ResponseModel updateTableStatus(Long tableId, String status);
    ResponseModel deleteTable(Long tableId);
}

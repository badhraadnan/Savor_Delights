package com.resturent.savorDelights.controller;


import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.tableDTO;
import com.resturent.savorDelights.service.TableService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/savor/delights/table")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class tableController {

    private final TableService tableService;

    @PostMapping("/add")
    public ResponseModel addTable(@RequestBody tableDTO dto) {
        return tableService.addTable(dto);
    }

    @GetMapping("/all")
    public ResponseModel getAllTables() {
        return tableService.getAllTables();
    }

    @GetMapping("/area")
    public ResponseModel getByArea(@RequestParam String area) {
        return tableService.getTablesByArea(area);
    }

    @PutMapping("/update-status/{id}")
    public ResponseModel updateStatus(@PathVariable Long id, @RequestParam String status) {
        return tableService.updateTableStatus(id, status);
    }

    @DeleteMapping("/delete/{tableId}")
    public ResponseModel deleteTable(@PathVariable long tableId){
        return tableService.deleteTable(tableId);
    }
}


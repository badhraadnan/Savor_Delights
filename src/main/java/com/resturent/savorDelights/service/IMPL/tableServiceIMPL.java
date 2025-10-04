package com.resturent.savorDelights.service.IMPL;

import com.resturent.savorDelights.Enum.Area;
import com.resturent.savorDelights.Enum.TableStatus;
import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.tableDTO;
import com.resturent.savorDelights.entity.Tables;
import com.resturent.savorDelights.repo.TableRepo;
import com.resturent.savorDelights.service.TableService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class tableServiceIMPL implements TableService {

    private final TableRepo tableRepository;

    @Override
    public ResponseModel addTable(tableDTO tableDTO) {
        Optional<Tables> existTable = tableRepository.findByTableNumber(tableDTO.getTableNumber());
        if (existTable.isPresent()){
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR,null,"Table Number Already Exist");
        }
        else {
            Tables table = tableDTO.toEntity(tableDTO);
            table.setStatus(TableStatus.AVAILABLE);
            Tables saveTable = tableRepository.save(table);
            return new ResponseModel(HttpStatus.OK,tableDTO.toDto(saveTable),"Table Added");
        }
    }

    @Override
    public ResponseModel getAllTables() {
        List<Tables> tables =tableRepository.findAll();
        List<tableDTO> dto = tables.stream()
                .map(tableDTO::toDto)
                .toList();
        return new ResponseModel(HttpStatus.OK,dto,"Success");
    }

    @Override
    public ResponseModel getTablesByArea(String area) {
        Area areaEnum = Area.valueOf(area);
        List<Tables> tables = tableRepository.findByArea(areaEnum);

        if (tables.isEmpty()){
            return new ResponseModel(HttpStatus.NOT_FOUND,null,"Tables Not Found In This Area");
        }else {
            List<tableDTO> dto = tables.stream()
                    .map(tableDTO::toDto)
                    .toList();

            return new ResponseModel(HttpStatus.OK, dto, "Success");
        }
    }

    @Override
    public ResponseModel updateTableStatus(Long tableId, String status) {
        Optional<Tables> existTable = tableRepository.findById(tableId);

        if (existTable.isPresent()) {
            Tables table = existTable.get();
            table.setStatus(TableStatus.valueOf(status.toUpperCase()));
            Tables saveTable = tableRepository.save(table);
            return new ResponseModel(HttpStatus.OK,tableDTO.toDto(saveTable),"Table status updated to " + status);
        }else {
            return new ResponseModel(HttpStatus.NOT_FOUND,null,"Not Updated");
        }
    }

    @Override
    public ResponseModel deleteTable(Long tableId) {
       Optional<Tables> existTable = tableRepository.findById(tableId);
       if (existTable.isPresent()){
           tableRepository.deleteById(tableId);
           return new ResponseModel(HttpStatus.OK,null,"Table Deleted");
       }else {
           return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR,null,"Table Not Delete Due to some ERROR");
       }
    }


}



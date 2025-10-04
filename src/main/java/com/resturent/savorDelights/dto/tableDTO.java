package com.resturent.savorDelights.dto;

import com.resturent.savorDelights.Enum.Area;
import com.resturent.savorDelights.Enum.TableStatus;
import com.resturent.savorDelights.entity.Tables;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class tableDTO {

    private Long tableId;

    private String tableNumber;

    private int capacity;

    private Area area;

    private TableStatus status;

    public static Tables toEntity(tableDTO tableDTO){
        return Tables.builder()
                .tableNumber(tableDTO.getTableNumber())
                .capacity(tableDTO.getCapacity())
                .area(tableDTO.getArea())
                .status(TableStatus.AVAILABLE)
                .build();
    }

    public static tableDTO toDto(Tables table){
        return tableDTO.builder()
                .tableId(table.getTableId())
                .tableNumber(table.getTableNumber())
                .capacity(table.getCapacity())
                .area(table.getArea())
                .status(table.getStatus())
                .build();
    }
}

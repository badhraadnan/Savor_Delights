package com.resturent.savorDelights.dto;

import com.resturent.savorDelights.Enum.Status;
import com.resturent.savorDelights.entity.Category;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class categoryDTO {

    private Long catId;

    private String name;

    @Enumerated(EnumType.STRING)
    private Status status;

    public static Category toEntity(categoryDTO  categoryDto){
        return Category.builder()
                .name(categoryDto.getName())
                .status(Status.ACTIVE)
                .build();
    }



    public static categoryDTO toDto(Category category) {
        return categoryDTO.builder()
                .catId(category.getCatId())
                .name(category.getName())
                .status(category.getStatus())
                .build();
    }
}

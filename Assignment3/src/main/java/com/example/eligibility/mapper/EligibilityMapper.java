package com.example.eligibility.mapper;

import com.example.eligibility.dto.EligibilityRequestDto;
import com.example.eligibility.dto.EligibilityResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EligibilityMapper {

    @Mapping(source = "customerId", target = "customerExternalId")
    @Mapping(source = "productId", target = "productCode")
    EligibilityResponseDto toResponse(EligibilityRequestDto request);
}

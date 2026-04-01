package com.bit.backend.mappers;

import com.bit.backend.dtos.ServiceCategoryDto;
import com.bit.backend.entities.ServiceCategoryEntity;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class ServiceCategoryMapperImpl implements ServiceCategoryMapper {

    @Override
    public ServiceCategoryDto toServiceCategoryDto(ServiceCategoryEntity serviceCategoryEntity) {
        if ( serviceCategoryEntity == null ) {
            return null;
        }

        ServiceCategoryDto serviceCategoryDto = new ServiceCategoryDto();

        serviceCategoryDto.setCategoryName( serviceCategoryEntity.getCategoryName() );
        serviceCategoryDto.setDescription( serviceCategoryEntity.getDescription() );
        serviceCategoryDto.setDisplayOrder( serviceCategoryEntity.getDisplayOrder() );
        if ( serviceCategoryEntity.getId() != null ) {
            serviceCategoryDto.setId( serviceCategoryEntity.getId() );
        }

        return serviceCategoryDto;
    }

    @Override
    public ServiceCategoryEntity toServiceCategoryEntity(ServiceCategoryDto serviceCategoryDto) {
        if ( serviceCategoryDto == null ) {
            return null;
        }

        ServiceCategoryEntity serviceCategoryEntity = new ServiceCategoryEntity();

        serviceCategoryEntity.setCategoryName( serviceCategoryDto.getCategoryName() );
        serviceCategoryEntity.setDescription( serviceCategoryDto.getDescription() );
        serviceCategoryEntity.setDisplayOrder( serviceCategoryDto.getDisplayOrder() );
        serviceCategoryEntity.setId( serviceCategoryDto.getId() );

        return serviceCategoryEntity;
    }

    @Override
    public List<ServiceCategoryDto> toServiceCategoryDtoList(List<ServiceCategoryEntity> serviceCategoryEntityList) {
        if ( serviceCategoryEntityList == null ) {
            return null;
        }

        List<ServiceCategoryDto> list = new ArrayList<ServiceCategoryDto>( serviceCategoryEntityList.size() );
        for ( ServiceCategoryEntity serviceCategoryEntity : serviceCategoryEntityList ) {
            list.add( toServiceCategoryDto( serviceCategoryEntity ) );
        }

        return list;
    }
}

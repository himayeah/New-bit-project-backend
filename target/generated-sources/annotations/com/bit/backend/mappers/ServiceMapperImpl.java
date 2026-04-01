package com.bit.backend.mappers;

import com.bit.backend.dtos.ServiceDto;
import com.bit.backend.entities.ServiceEntity;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class ServiceMapperImpl implements ServiceMapper {

    @Autowired
    private ServiceCategoryMapper serviceCategoryMapper;

    @Override
    public ServiceDto toServiceDto(ServiceEntity serviceEntity) {
        if ( serviceEntity == null ) {
            return null;
        }

        ServiceDto serviceDto = new ServiceDto();

        serviceDto.setColorCode( serviceEntity.getColorCode() );
        serviceDto.setCommission( serviceEntity.getCommission() );
        serviceDto.setDescription( serviceEntity.getDescription() );
        serviceDto.setDuration( serviceEntity.getDuration() );
        if ( serviceEntity.getId() != null ) {
            serviceDto.setId( serviceEntity.getId() );
        }
        serviceDto.setIsActive( serviceEntity.getIsActive() );
        serviceDto.setPrice( serviceEntity.getPrice() );
        serviceDto.setServiceCategory( serviceCategoryMapper.toServiceCategoryDto( serviceEntity.getServiceCategory() ) );
        serviceDto.setServiceName( serviceEntity.getServiceName() );

        return serviceDto;
    }

    @Override
    public ServiceEntity toServiceEntity(ServiceDto serviceDto) {
        if ( serviceDto == null ) {
            return null;
        }

        ServiceEntity serviceEntity = new ServiceEntity();

        serviceEntity.setColorCode( serviceDto.getColorCode() );
        serviceEntity.setCommission( serviceDto.getCommission() );
        serviceEntity.setDescription( serviceDto.getDescription() );
        serviceEntity.setDuration( serviceDto.getDuration() );
        serviceEntity.setId( serviceDto.getId() );
        serviceEntity.setIsActive( serviceDto.getIsActive() );
        serviceEntity.setPrice( serviceDto.getPrice() );
        serviceEntity.setServiceCategory( serviceCategoryMapper.toServiceCategoryEntity( serviceDto.getServiceCategory() ) );
        serviceEntity.setServiceName( serviceDto.getServiceName() );

        return serviceEntity;
    }

    @Override
    public List<ServiceDto> toServiceDtoList(List<ServiceEntity> serviceEntityList) {
        if ( serviceEntityList == null ) {
            return null;
        }

        List<ServiceDto> list = new ArrayList<ServiceDto>( serviceEntityList.size() );
        for ( ServiceEntity serviceEntity : serviceEntityList ) {
            list.add( toServiceDto( serviceEntity ) );
        }

        return list;
    }
}

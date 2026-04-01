package com.bit.backend.mappers;

import com.bit.backend.dtos.SupplierDto;
import com.bit.backend.entities.SupplierEntity;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class SupplierMapperImpl implements SupplierMapper {

    @Override
    public SupplierDto toSupplierDto(SupplierEntity supplierEntity) {
        if ( supplierEntity == null ) {
            return null;
        }

        SupplierDto supplierDto = new SupplierDto();

        supplierDto.setAddress( supplierEntity.getAddress() );
        supplierDto.setContactName( supplierEntity.getContactName() );
        supplierDto.setEmailAddress( supplierEntity.getEmailAddress() );
        supplierDto.setId( supplierEntity.getId() );
        supplierDto.setPaymentTerms( supplierEntity.getPaymentTerms() );
        supplierDto.setPhoneNumber( supplierEntity.getPhoneNumber() );
        supplierDto.setSupplierName( supplierEntity.getSupplierName() );

        return supplierDto;
    }

    @Override
    public SupplierEntity toSupplierEntity(SupplierDto supplierDto) {
        if ( supplierDto == null ) {
            return null;
        }

        SupplierEntity supplierEntity = new SupplierEntity();

        supplierEntity.setAddress( supplierDto.getAddress() );
        supplierEntity.setContactName( supplierDto.getContactName() );
        supplierEntity.setEmailAddress( supplierDto.getEmailAddress() );
        supplierEntity.setId( supplierDto.getId() );
        supplierEntity.setPaymentTerms( supplierDto.getPaymentTerms() );
        supplierEntity.setPhoneNumber( supplierDto.getPhoneNumber() );
        supplierEntity.setSupplierName( supplierDto.getSupplierName() );

        return supplierEntity;
    }

    @Override
    public List<SupplierDto> toSupplierDtoList(List<SupplierEntity> supplierEntityList) {
        if ( supplierEntityList == null ) {
            return null;
        }

        List<SupplierDto> list = new ArrayList<SupplierDto>( supplierEntityList.size() );
        for ( SupplierEntity supplierEntity : supplierEntityList ) {
            list.add( toSupplierDto( supplierEntity ) );
        }

        return list;
    }
}

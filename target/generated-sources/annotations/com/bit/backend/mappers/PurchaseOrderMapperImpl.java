package com.bit.backend.mappers;

import com.bit.backend.dtos.PurchaseOrderDto;
import com.bit.backend.dtos.SupplierDto;
import com.bit.backend.entities.PurchaseOrderEntity;
import com.bit.backend.entities.SupplierEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class PurchaseOrderMapperImpl implements PurchaseOrderMapper {

    @Override
    public PurchaseOrderDto toDto(PurchaseOrderEntity entity) {
        if ( entity == null ) {
            return null;
        }

        PurchaseOrderDto purchaseOrderDto = new PurchaseOrderDto();

        purchaseOrderDto.setSupplier( supplierEntityToSupplierDto( entity.getSupplier() ) );
        purchaseOrderDto.setSupplierId( entitySupplierId( entity ) );
        purchaseOrderDto.setExpectedDeliveryDate( entity.getExpectedDeliveryDate() );
        purchaseOrderDto.setId( entity.getId() );
        purchaseOrderDto.setNotes( entity.getNotes() );
        purchaseOrderDto.setOrderDate( entity.getOrderDate() );
        purchaseOrderDto.setOrderNumber( entity.getOrderNumber() );
        purchaseOrderDto.setStatus( entity.getStatus() );
        purchaseOrderDto.setTotalAmount( entity.getTotalAmount() );

        return purchaseOrderDto;
    }

    @Override
    public PurchaseOrderEntity toEntity(PurchaseOrderDto dto) {
        if ( dto == null ) {
            return null;
        }

        PurchaseOrderEntity purchaseOrderEntity = new PurchaseOrderEntity();

        purchaseOrderEntity.setExpectedDeliveryDate( dto.getExpectedDeliveryDate() );
        purchaseOrderEntity.setId( dto.getId() );
        purchaseOrderEntity.setNotes( dto.getNotes() );
        purchaseOrderEntity.setOrderDate( dto.getOrderDate() );
        purchaseOrderEntity.setOrderNumber( dto.getOrderNumber() );
        purchaseOrderEntity.setStatus( dto.getStatus() );
        purchaseOrderEntity.setTotalAmount( dto.getTotalAmount() );

        return purchaseOrderEntity;
    }

    protected SupplierDto supplierEntityToSupplierDto(SupplierEntity supplierEntity) {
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

    private Long entitySupplierId(PurchaseOrderEntity purchaseOrderEntity) {
        if ( purchaseOrderEntity == null ) {
            return null;
        }
        SupplierEntity supplier = purchaseOrderEntity.getSupplier();
        if ( supplier == null ) {
            return null;
        }
        Long id = supplier.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}

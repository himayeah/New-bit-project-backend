package com.bit.backend.mappers;

import com.bit.backend.dtos.PurchaseOrderDetailDto;
import com.bit.backend.entities.ProductEntity;
import com.bit.backend.entities.PurchaseOrderDetailEntity;
import com.bit.backend.entities.PurchaseOrderEntity;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class PurchaseOrderDetailMapperImpl implements PurchaseOrderDetailMapper {

    @Override
    public PurchaseOrderDetailEntity toEntity(PurchaseOrderDetailDto dto) {
        if ( dto == null ) {
            return null;
        }

        PurchaseOrderDetailEntity purchaseOrderDetailEntity = new PurchaseOrderDetailEntity();

        purchaseOrderDetailEntity.setPurchaseOrder( purchaseOrderDetailDtoToPurchaseOrderEntity( dto ) );
        purchaseOrderDetailEntity.setProduct( purchaseOrderDetailDtoToProductEntity( dto ) );
        purchaseOrderDetailEntity.setId( dto.getId() );
        purchaseOrderDetailEntity.setQuantityOrdered( dto.getQuantityOrdered() );
        purchaseOrderDetailEntity.setUnitPrice( dto.getUnitPrice() );

        return purchaseOrderDetailEntity;
    }

    @Override
    public PurchaseOrderDetailDto toDto(PurchaseOrderDetailEntity entity) {
        if ( entity == null ) {
            return null;
        }

        PurchaseOrderDetailDto.PurchaseOrderDetailDtoBuilder purchaseOrderDetailDto = PurchaseOrderDetailDto.builder();

        purchaseOrderDetailDto.purchaseOrderId( entityPurchaseOrderId( entity ) );
        purchaseOrderDetailDto.productId( entityProductId( entity ) );
        purchaseOrderDetailDto.productName( entityProductProductName( entity ) );
        purchaseOrderDetailDto.id( entity.getId() );
        purchaseOrderDetailDto.quantityOrdered( entity.getQuantityOrdered() );
        purchaseOrderDetailDto.unitPrice( entity.getUnitPrice() );

        return purchaseOrderDetailDto.build();
    }

    @Override
    public List<PurchaseOrderDetailDto> toDtoList(List<PurchaseOrderDetailEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<PurchaseOrderDetailDto> list = new ArrayList<PurchaseOrderDetailDto>( entities.size() );
        for ( PurchaseOrderDetailEntity purchaseOrderDetailEntity : entities ) {
            list.add( toDto( purchaseOrderDetailEntity ) );
        }

        return list;
    }

    protected PurchaseOrderEntity purchaseOrderDetailDtoToPurchaseOrderEntity(PurchaseOrderDetailDto purchaseOrderDetailDto) {
        if ( purchaseOrderDetailDto == null ) {
            return null;
        }

        PurchaseOrderEntity purchaseOrderEntity = new PurchaseOrderEntity();

        purchaseOrderEntity.setId( purchaseOrderDetailDto.getPurchaseOrderId() );

        return purchaseOrderEntity;
    }

    protected ProductEntity purchaseOrderDetailDtoToProductEntity(PurchaseOrderDetailDto purchaseOrderDetailDto) {
        if ( purchaseOrderDetailDto == null ) {
            return null;
        }

        ProductEntity productEntity = new ProductEntity();

        productEntity.setId( purchaseOrderDetailDto.getProductId() );

        return productEntity;
    }

    private Long entityPurchaseOrderId(PurchaseOrderDetailEntity purchaseOrderDetailEntity) {
        if ( purchaseOrderDetailEntity == null ) {
            return null;
        }
        PurchaseOrderEntity purchaseOrder = purchaseOrderDetailEntity.getPurchaseOrder();
        if ( purchaseOrder == null ) {
            return null;
        }
        Long id = purchaseOrder.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long entityProductId(PurchaseOrderDetailEntity purchaseOrderDetailEntity) {
        if ( purchaseOrderDetailEntity == null ) {
            return null;
        }
        ProductEntity product = purchaseOrderDetailEntity.getProduct();
        if ( product == null ) {
            return null;
        }
        Long id = product.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityProductProductName(PurchaseOrderDetailEntity purchaseOrderDetailEntity) {
        if ( purchaseOrderDetailEntity == null ) {
            return null;
        }
        ProductEntity product = purchaseOrderDetailEntity.getProduct();
        if ( product == null ) {
            return null;
        }
        String productName = product.getProductName();
        if ( productName == null ) {
            return null;
        }
        return productName;
    }
}

package com.bit.backend.mappers;

import com.bit.backend.dtos.GrnDto;
import com.bit.backend.entities.GrnEntity;
import com.bit.backend.entities.ProductEntity;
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
public class GrnMapperImpl implements GrnMapper {

    @Override
    public GrnEntity toEntity(GrnDto dto) {
        if ( dto == null ) {
            return null;
        }

        GrnEntity grnEntity = new GrnEntity();

        grnEntity.setPurchaseOrder( grnDtoToPurchaseOrderEntity( dto ) );
        grnEntity.setProduct( grnDtoToProductEntity( dto ) );
        grnEntity.setId( dto.getId() );
        grnEntity.setOrderedDate( dto.getOrderedDate() );
        grnEntity.setOrderedQuantity( dto.getOrderedQuantity() );
        grnEntity.setReceivedDate( dto.getReceivedDate() );
        grnEntity.setReceivedQuantity( dto.getReceivedQuantity() );
        grnEntity.setRemarks( dto.getRemarks() );
        grnEntity.setStatus( dto.getStatus() );

        return grnEntity;
    }

    @Override
    public GrnDto toDto(GrnEntity entity) {
        if ( entity == null ) {
            return null;
        }

        GrnDto.GrnDtoBuilder grnDto = GrnDto.builder();

        grnDto.purchaseOrderId( entityPurchaseOrderId( entity ) );
        grnDto.productId( entityProductId( entity ) );
        grnDto.productName( entityProductProductName( entity ) );
        grnDto.id( entity.getId() );
        grnDto.orderedDate( entity.getOrderedDate() );
        grnDto.orderedQuantity( entity.getOrderedQuantity() );
        grnDto.receivedDate( entity.getReceivedDate() );
        grnDto.receivedQuantity( entity.getReceivedQuantity() );
        grnDto.remarks( entity.getRemarks() );
        grnDto.status( entity.getStatus() );

        return grnDto.build();
    }

    @Override
    public List<GrnDto> toDtoList(List<GrnEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<GrnDto> list = new ArrayList<GrnDto>( entities.size() );
        for ( GrnEntity grnEntity : entities ) {
            list.add( toDto( grnEntity ) );
        }

        return list;
    }

    protected PurchaseOrderEntity grnDtoToPurchaseOrderEntity(GrnDto grnDto) {
        if ( grnDto == null ) {
            return null;
        }

        PurchaseOrderEntity purchaseOrderEntity = new PurchaseOrderEntity();

        purchaseOrderEntity.setId( grnDto.getPurchaseOrderId() );

        return purchaseOrderEntity;
    }

    protected ProductEntity grnDtoToProductEntity(GrnDto grnDto) {
        if ( grnDto == null ) {
            return null;
        }

        ProductEntity productEntity = new ProductEntity();

        productEntity.setId( grnDto.getProductId() );

        return productEntity;
    }

    private Long entityPurchaseOrderId(GrnEntity grnEntity) {
        if ( grnEntity == null ) {
            return null;
        }
        PurchaseOrderEntity purchaseOrder = grnEntity.getPurchaseOrder();
        if ( purchaseOrder == null ) {
            return null;
        }
        Long id = purchaseOrder.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long entityProductId(GrnEntity grnEntity) {
        if ( grnEntity == null ) {
            return null;
        }
        ProductEntity product = grnEntity.getProduct();
        if ( product == null ) {
            return null;
        }
        Long id = product.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityProductProductName(GrnEntity grnEntity) {
        if ( grnEntity == null ) {
            return null;
        }
        ProductEntity product = grnEntity.getProduct();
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

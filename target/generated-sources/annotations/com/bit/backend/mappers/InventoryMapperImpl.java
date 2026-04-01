package com.bit.backend.mappers;

import com.bit.backend.dtos.InventoryDto;
import com.bit.backend.dtos.ProductDto;
import com.bit.backend.entities.InventoryEntity;
import com.bit.backend.entities.ProductEntity;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class InventoryMapperImpl implements InventoryMapper {

    @Override
    public InventoryDto toDto(InventoryEntity entity) {
        if ( entity == null ) {
            return null;
        }

        InventoryDto.InventoryDtoBuilder inventoryDto = InventoryDto.builder();

        inventoryDto.productId( entityProductId( entity ) );
        inventoryDto.currentStock( entity.getCurrentStock() );
        inventoryDto.id( entity.getId() );
        inventoryDto.lastRestockedDate( entity.getLastRestockedDate() );
        inventoryDto.maximumStock( entity.getMaximumStock() );
        inventoryDto.minimumStock( entity.getMinimumStock() );
        inventoryDto.product( productEntityToProductDto( entity.getProduct() ) );
        inventoryDto.shelfLocation( entity.getShelfLocation() );

        return inventoryDto.build();
    }

    @Override
    public InventoryEntity toEntity(InventoryDto dto) {
        if ( dto == null ) {
            return null;
        }

        InventoryEntity inventoryEntity = new InventoryEntity();

        inventoryEntity.setProduct( inventoryDtoToProductEntity( dto ) );
        inventoryEntity.setCurrentStock( dto.getCurrentStock() );
        inventoryEntity.setId( dto.getId() );
        inventoryEntity.setLastRestockedDate( dto.getLastRestockedDate() );
        inventoryEntity.setMaximumStock( dto.getMaximumStock() );
        inventoryEntity.setMinimumStock( dto.getMinimumStock() );
        inventoryEntity.setShelfLocation( dto.getShelfLocation() );

        return inventoryEntity;
    }

    @Override
    public List<InventoryDto> toDtoList(List<InventoryEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<InventoryDto> list = new ArrayList<InventoryDto>( entities.size() );
        for ( InventoryEntity inventoryEntity : entities ) {
            list.add( toDto( inventoryEntity ) );
        }

        return list;
    }

    private Long entityProductId(InventoryEntity inventoryEntity) {
        if ( inventoryEntity == null ) {
            return null;
        }
        ProductEntity product = inventoryEntity.getProduct();
        if ( product == null ) {
            return null;
        }
        Long id = product.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected ProductDto productEntityToProductDto(ProductEntity productEntity) {
        if ( productEntity == null ) {
            return null;
        }

        ProductDto productDto = new ProductDto();

        productDto.setBarcode( productEntity.getBarcode() );
        productDto.setCategoryName( productEntity.getCategoryName() );
        productDto.setId( productEntity.getId() );
        productDto.setProductDescription( productEntity.getProductDescription() );
        productDto.setProductName( productEntity.getProductName() );
        productDto.setPurchasePrice( productEntity.getPurchasePrice() );
        productDto.setReOrderLevel( productEntity.getReOrderLevel() );
        productDto.setSellingPrice( productEntity.getSellingPrice() );
        productDto.setSku( productEntity.getSku() );
        productDto.setTaxable( productEntity.isTaxable() );
        productDto.setUnit( productEntity.getUnit() );

        return productDto;
    }

    protected ProductEntity inventoryDtoToProductEntity(InventoryDto inventoryDto) {
        if ( inventoryDto == null ) {
            return null;
        }

        ProductEntity productEntity = new ProductEntity();

        productEntity.setId( inventoryDto.getProductId() );

        return productEntity;
    }
}

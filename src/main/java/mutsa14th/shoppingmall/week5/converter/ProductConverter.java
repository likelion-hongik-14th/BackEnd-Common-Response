package mutsa14th.shoppingmall.week5.converter;

import mutsa14th.shoppingmall.week5.dto.ProductResponseDto;
import mutsa14th.shoppingmall.week5.entity.Product;
import org.springframework.stereotype.Component;


public class ProductConverter {

    public static ProductResponseDto toResponse(Product product) {
        return ProductResponseDto.builder()
                .id(product.getId())
                .name(product.getName())
                .content(product.getContent())
                .price(product.getPrice())
                .build();
    }
}

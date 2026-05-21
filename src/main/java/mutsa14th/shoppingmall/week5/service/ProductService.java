package mutsa14th.shoppingmall.week5.service;

import lombok.RequiredArgsConstructor;
import mutsa14th.shoppingmall.week5.dto.ProductResponseDto;
import mutsa14th.shoppingmall.week5.entity.Product;
import mutsa14th.shoppingmall.week5.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import mutsa14th.shoppingmall.week5.converter.ProductConverter;
import java.util.List;


@Service
@Transactional
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;


    //상품 전체조회
    public List<ProductResponseDto> getAllProducts() {
        List<Product> products = productRepository.findAll();

         return products.stream()
                .map(ProductConverter::toResponse) // 컨버터 활용
                .toList();
    }

}

package mutsa14th.shoppingmall.week5.controller;


import lombok.RequiredArgsConstructor;
import mutsa14th.shoppingmall.week5.dto.ProductResponseDto;
import mutsa14th.shoppingmall.week5.global.apiPayload.ApiResponse;
import mutsa14th.shoppingmall.week5.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ApiResponse<List<ProductResponseDto>> getAllProducts()
    {
        List<ProductResponseDto> response = productService.getAllProducts();

        return ApiResponse.onSuccess("상품 전체조회에 성공했습니다.", response);
    }

}

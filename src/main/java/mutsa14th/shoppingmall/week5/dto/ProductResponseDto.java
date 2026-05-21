package mutsa14th.shoppingmall.week5.dto;


import lombok.Builder;
import lombok.Getter;

/**
 * 상품 정보 응답 DTO
 */
@Getter
@Builder
public class ProductResponseDto {

    /** 상품 ID */
    private Long id;
    /** 상품명 */
    private String name;
    /** 상품 설명 */
    private String content;
    /** 상품 가격(원) */
    private Integer price;

}

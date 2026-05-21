package mutsa14th.shoppingmall.week5.repository;

import mutsa14th.shoppingmall.week5.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  ProductRepository  extends JpaRepository<Product, Long> {

}

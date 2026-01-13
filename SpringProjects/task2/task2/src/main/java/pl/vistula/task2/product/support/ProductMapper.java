package pl.vistula.task2.product.support;

import org.springframework.stereotype.Component;
import pl.vistula.task2.product.api.request.ProductRequest;
import pl.vistula.task2.product.api.request.UpdateProductRequest;
import pl.vistula.task2.product.api.response.ProductResponse;
import pl.vistula.task2.product.domain.Product;

@Component
public class ProductMapper {

    public Product toProduct(ProductRequest req) {
        return new Product(req.getName());
    }

    public ProductResponse toProductResponse(Product productBeforeUpdate) {
        return new ProductResponse(productBeforeUpdate.getId(), productBeforeUpdate.getName());
    }



    public ProductResponse toProductResponse(Product productBeforeUpdate, UpdateProductRequest req) {
        return new ProductResponse(productBeforeUpdate.getId(), productBeforeUpdate.getName());
    }
}

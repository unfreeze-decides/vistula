package pl.vistula.task2.product.service;

import org.springframework.stereotype.Service;
import pl.vistula.task2.product.api.request.ProductRequest;
import pl.vistula.task2.product.api.request.UpdateProductRequest;
import pl.vistula.task2.product.api.response.ProductResponse;
import pl.vistula.task2.product.domain.Product;
import pl.vistula.task2.product.repository.ProductRepository;
import pl.vistula.task2.product.support.ProductExceptionSupplier;
import pl.vistula.task2.product.support.ProductMapper;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;
    private final ProductMapper mapper;
    private final ProductExceptionSupplier exceptionSupplier;

    public ProductService(ProductRepository repo, ProductMapper mapper, ProductExceptionSupplier exceptionSupplier) {
        this.repo = repo;
        this.mapper = mapper;
        this.exceptionSupplier = exceptionSupplier;
    }

    public ProductResponse create(ProductRequest req) {
        Product saved = repo.save(mapper.toProduct(req));
        return mapper.toProductResponse(saved);
    }

    public ProductResponse find(Long id) {
        Product product = repo.findById(id).orElseThrow(exceptionSupplier.productNotFound(id));
        return mapper.toProductResponse(product);
    }

    public List<ProductResponse> findAll() {
        return repo.findAll().stream()
                .map(mapper::toProductResponse)
                .toList();
    }

    public ProductResponse update(Long id, UpdateProductRequest req) {
        Product product = repo.findById(id).orElseThrow(exceptionSupplier.productNotFound(id));

        // сохраним "до"
        Product before = new Product(product.getName());
        before.setId(product.getId());

        // обновим
        product.setName(req.getName());
        repo.save(product);

        // по доку возвращаем "до"
        return mapper.toProductResponse(before, req);
    }

    public void delete(Long id) {
        Product product = repo.findById(id).orElseThrow(exceptionSupplier.productNotFound(id));
        repo.deleteById(product.getId());
    }
}

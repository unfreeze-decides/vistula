package pl.vistula.task2.product.support;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import pl.vistula.task2.product.support.exception.ProductNotFoundException;
import pl.vistula.task2.shared.api.response.ErrorMessageResponse;

@ControllerAdvice
public class ProductExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorMessageResponse> handle(ProductNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorMessageResponse(ex.getMessage()));
    }
}

package com.danimo.inventory.product.infrastructure.inputadapters.rest;

import com.danimo.inventory.common.infrastructure.annotations.WebAdapter;
import com.danimo.inventory.product.application.inputadapters.*;
import com.danimo.inventory.product.application.outputadapters.persistence.FindingProductByIdOutputPort;
import com.danimo.inventory.product.application.usecases.createproduct.CreateProductDto;
import com.danimo.inventory.product.domain.Product;
import com.danimo.inventory.product.infrastructure.inputadapters.rest.dto.CreateProductRequest;
import com.danimo.inventory.product.infrastructure.inputadapters.rest.dto.ProductResponse;
import com.danimo.inventory.product.infrastructure.inputadapters.rest.dto.UpdateProductRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "Products", description = "Operaciones relacionadas con los productos")
@RestController
@RequestMapping("/v1/products")
@WebAdapter
public class ProductControllerAdapter {
    private final CreatingProductInputPort creatingProductInputPort;
    private final FindAllProductInputPort findAllProductInputPort;
    private final FindByIdProductInputPort findByIdProductInputPort;
    private final UpdateProductInputPort updateProductInputPort;
    private final ChangeStatusProductoInputPort changeStatusProductInputPort;

    @Autowired
    public ProductControllerAdapter(CreatingProductInputPort creatingProductInputPort, FindAllProductInputPort findAllProductInputPort,
                                    FindByIdProductInputPort findByIdProductInputPort, UpdateProductInputPort updateProductInputPort,
                                    ChangeStatusProductoInputPort changeStatusProductInputPort) {
        this.creatingProductInputPort = creatingProductInputPort;
        this.findAllProductInputPort = findAllProductInputPort;
        this.findByIdProductInputPort = findByIdProductInputPort;
        this.updateProductInputPort = updateProductInputPort;
        this.changeStatusProductInputPort = changeStatusProductInputPort;
    }

    @Operation(
            summary = "Crear nuevo producto",
            description = "Devuelve la información del producto correspondiente."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto creado"),
            @ApiResponse(responseCode = "404", description = "Producto no creado")
    })
    @PostMapping
    @Transactional
    public ResponseEntity<ProductResponse> createProduct(@RequestBody CreateProductRequest dto){
        CreateProductDto objectAdaptedFromRestToDomain = dto.toDomain();

        Product product = creatingProductInputPort.createProduct(objectAdaptedFromRestToDomain);

        ProductResponse response = ProductResponse.fromDomain(product);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "Obtener los productos existentes",
            description = "Devuelve la información de todos los productos."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Productos encontrados"),
            @ApiResponse(responseCode = "404", description = "Productos no encontrados")
    })
    @GetMapping()
    @Transactional
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        List<ProductResponse> products = findAllProductInputPort.findAll()
                .stream()
                .map(ProductResponse::fromDomain)
                .toList();

        return ResponseEntity.ok(products);
    }

    @Operation(
            summary = "Busca el producto",
            description = "Devuelve el producto si existe."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto encontrado"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @GetMapping("/{id}")
    @Transactional
    public ResponseEntity<ProductResponse> getProductById(@PathVariable String id) {
        Product order = findByIdProductInputPort.findById(UUID.fromString(id));

        return ResponseEntity.ok(ProductResponse.fromDomain(order));
    }

    @Operation(
            summary = "Editar un producto",
            description = "Devuelve el producto actualizado."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto actualizado"),
            @ApiResponse(responseCode = "404", description = "Producto no actualizado")
    })
    @PutMapping
    @Transactional
    public ResponseEntity<ProductResponse> updateProduct(@RequestBody UpdateProductRequest dto) {
        Product product = updateProductInputPort.updateProduct(dto.toDomain());
        return ResponseEntity.ok(ProductResponse.fromDomain(product));
    }

    @Operation(
            summary = "Cambiar el estado un producto",
            description = "Devuelve el producto actualizado."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto actualizado"),
            @ApiResponse(responseCode = "404", description = "Producto no actualizado")
    })
    @PutMapping("/{id}/status/{status}")
    @Transactional
    public ResponseEntity<ProductResponse> updateStatusProduct(@PathVariable String id, @PathVariable boolean status) {
        Product product = changeStatusProductInputPort.changeStatus(UUID.fromString(id), status);
        return ResponseEntity.ok(ProductResponse.fromDomain(product));
    }

}

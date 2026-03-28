package com.danimo.inventory.stock.infrastructure.inputadapters.rest;

import com.danimo.inventory.common.infrastructure.annotations.WebAdapter;
import com.danimo.inventory.stock.application.inputports.*;
import com.danimo.inventory.stock.application.usecases.createstock.CreateStockDto;
import com.danimo.inventory.stock.domain.Stock;
import com.danimo.inventory.stock.infrastructure.inputadapters.rest.dto.StockRequest;
import com.danimo.inventory.stock.infrastructure.inputadapters.rest.dto.StockResponse;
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

@Tag(name = "Stock", description = "Operaciones relacionalas con el stock de los productos")
@RestController
@RequestMapping("/v1/stock")
@WebAdapter
public class StockControllerAdapter {
    private final CreatingStockInputPort creatingStockInputPort;
    private final FindAllByLocationIdInputPort findAllByLocationIdInputPort;
    private final FindAllInputPort findAllInputPort;
    private final FindByIdAndLocationInputPort findByIdAndLocationInputPort;
    private final FindStockByIdInputPort findStockByIdInputPort;

    @Autowired
    public StockControllerAdapter(CreatingStockInputPort creatingStockInputPort, FindAllByLocationIdInputPort findAllByLocationIdInputPort, FindAllInputPort findAllInputPort, FindByIdAndLocationInputPort findByIdAndLocationInputPort, FindStockByIdInputPort findStockByIdInputPort) {
        this.creatingStockInputPort = creatingStockInputPort;
        this.findAllByLocationIdInputPort = findAllByLocationIdInputPort;
        this.findAllInputPort = findAllInputPort;
        this.findByIdAndLocationInputPort = findByIdAndLocationInputPort;
        this.findStockByIdInputPort = findStockByIdInputPort;
    }

    @Operation(
            summary = "Crear nuevo stock",
            description = "Devuelve la información de un stock correspondiente."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Stock creado"),
            @ApiResponse(responseCode = "404", description = "Stock no creado")
    })
    @PostMapping
    @Transactional
    public ResponseEntity<StockResponse> createStock(@RequestBody StockRequest dto){
        CreateStockDto objectAdaptedFromRestToDomain = dto.toDomain();

        Stock stock = creatingStockInputPort.createStock(objectAdaptedFromRestToDomain);

        StockResponse response = StockResponse.fromDomain(stock);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "Obtener todos los stock existentes",
            description = "Devuelve la información de todos los stock."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Stock encontrado"),
            @ApiResponse(responseCode = "404", description = "Stock no encontrado")
    })
    @GetMapping()
    @Transactional
    public ResponseEntity<List<StockResponse>> getAllStock() {
        List<StockResponse> stocks = findAllInputPort.findAll()
                .stream()
                .map(StockResponse::fromDomain)
                .toList();

        return ResponseEntity.ok(stocks);
    }

    @Operation(
            summary = "Busca el stock",
            description = "Devuelve el stock si existe."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Stock encontrado"),
            @ApiResponse(responseCode = "404", description = "Stock no encontrado")
    })
    @GetMapping("/{id}")
    @Transactional
    public ResponseEntity<StockResponse> getStockById(@PathVariable String id) {
        Stock stock = findStockByIdInputPort.findStockById(UUID.fromString(id));

        return ResponseEntity.ok(StockResponse.fromDomain(stock));
    }

    @Operation(
            summary = "Busca el stock por locationId",
            description = "Devuelve todo el stock que existe."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Stock encontrado"),
            @ApiResponse(responseCode = "404", description = "Stock no encontrado")
    })
    @GetMapping("/locationId/{id}")
    @Transactional
    public ResponseEntity<List<StockResponse>> getAllStockByLocationId(@PathVariable String id) {
        List<Stock> stock = findAllByLocationIdInputPort.findAllByLocationId(UUID.fromString(id));

        return ResponseEntity.ok(stock.stream().map(StockResponse::fromDomain).toList());
    }

    @Operation(
            summary = "Busca el stock por producto y location",
            description = "Devuelve el stock si existe."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Stock encontrado"),
            @ApiResponse(responseCode = "404", description = "Stock no encontrado")
    })
    @GetMapping("/locationId/{id}/product/{productId}")
    @Transactional
    public ResponseEntity<StockResponse> getAllStockByProductIdAndLocationId(@PathVariable String id, @PathVariable String productId) {
        Stock stock = findByIdAndLocationInputPort.findByIdAndByLocation( UUID.fromString(productId),UUID.fromString(id));

        return ResponseEntity.ok(StockResponse.fromDomain(stock));
    }
}

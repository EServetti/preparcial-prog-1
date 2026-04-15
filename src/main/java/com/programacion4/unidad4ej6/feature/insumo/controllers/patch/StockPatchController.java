package com.programacion4.unidad4ej6.feature.insumo.controllers.patch;

import org.springframework.web.bind.annotation.*;

import com.programacion4.unidad4ej6.feature.insumo.dtos.request.MovimientoStockDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.MovimientoStockResponseDTO;

import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoMoverStockService;
import com.programacion4.unidad4ej6.config.BaseResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/insumos")
@AllArgsConstructor
public class StockPatchController {
    
    private final IInsumoMoverStockService insumoMoverStockService;

    @PatchMapping("/stock/{id}")
    public ResponseEntity<BaseResponse<MovimientoStockResponseDTO>> moverStock(
        @PathVariable Long id,
        @Valid @RequestBody MovimientoStockDTO dto
    ) {
        return ResponseEntity.status(HttpStatus.OK)
        .body(BaseResponse.ok(
            insumoMoverStockService.moverStock(id, dto), 
            "Movimiento de stock realizado correctamente"
            )
        );
    }
}

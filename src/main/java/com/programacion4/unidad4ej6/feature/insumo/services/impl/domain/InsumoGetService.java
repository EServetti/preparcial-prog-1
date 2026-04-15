package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;


import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.commons.IInsumoFindAllService;
import lombok.AllArgsConstructor;

import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoGetService;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.mappers.InsumoMapper;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.commons.IInsumoFindByIdService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class InsumoGetService implements IInsumoGetService {
    
    private final IInsumoFindByIdService insumoFindByIdService;
    private final IInsumoFindAllService insumoFindAllService;

    @Override
    public List<InsumoResponseDTO> getInsumos() {
        List<Insumo> insumos = insumoFindAllService.findAll();
        List<InsumoResponseDTO> insumoResponseDTOs = new ArrayList<>();
        for (Insumo insumo : insumos) {
            insumoResponseDTOs.add(InsumoMapper.toResponseDTO(insumo));
        }
        return insumoResponseDTOs;
    }

    @Override
    public InsumoResponseDTO getInsumo(Long id) {
        return InsumoMapper.toResponseDTO(insumoFindByIdService.findByIdAndActivoTrue(id));
    }
}

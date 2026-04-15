package com.programacion4.unidad4ej6.feature.insumo.services.impl.commons;

import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.commons.IInsumoFindAllService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@AllArgsConstructor
public class InsumoFindAllService implements IInsumoFindAllService {
    private final IInsumoRepository insumoRepository;

    @Override
    public List<Insumo> findAll() {
        return StreamSupport.stream(insumoRepository.findAll().spliterator(), false)
                .collect(Collectors.toList());
    }
}

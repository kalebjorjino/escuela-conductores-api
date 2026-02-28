package com.escuelaconductores.api.util;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Utilidad para conversiones entre entidades y DTOs
 */
@Component
public class MapperUtils {

    private final ModelMapper modelMapper;

    public MapperUtils() {
        this.modelMapper = new ModelMapper();
        this.modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setSkipNullEnabled(true);
    }

    /**
     * Convierte una entidad a DTO
     */
    public <S, T> T map(S source, Class<T> targetClass) {
        if (source == null) {
            return null;
        }
        return modelMapper.map(source, targetClass);
    }

    /**
     * Convierte una lista de entidades a lista de DTOs
     */
    public <S, T> List<T> mapList(List<S> source, Class<T> targetClass) {
        if (source == null) {
            return null;
        }
        return source.stream()
                .map(element -> map(element, targetClass))
                .collect(Collectors.toList());
    }

    /**
     * Convierte una página de entidades a página de DTOs
     */
    public <S, T> Page<T> mapPage(Page<S> source, Class<T> targetClass) {
        if (source == null) {
            return null;
        }
        return source.map(element -> map(element, targetClass));
    }

    /**
     * Copia propiedades de un objeto a otro (útil para actualizaciones parciales)
     */
    public <S, T> void copyProperties(S source, T target) {
        if (source != null && target != null) {
            modelMapper.map(source, target);
        }
    }

    /**
     * Obtiene el ModelMapper configurado
     */
    public ModelMapper getModelMapper() {
        return modelMapper;
    }
}

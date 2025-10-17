package com.karim.helloworld.mapper;

import com.karim.helloworld.dto.HelloResponse;
import com.karim.helloworld.entity.DummyEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface HelloMapper {

    HelloResponse toResponse(DummyEntity entity);
}

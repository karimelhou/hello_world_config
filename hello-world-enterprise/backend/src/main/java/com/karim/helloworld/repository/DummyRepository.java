package com.karim.helloworld.repository;

import com.karim.helloworld.entity.DummyEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DummyRepository extends JpaRepository<DummyEntity, Long> {

    Optional<DummyEntity> findFirstByOrderByIdAsc();
}

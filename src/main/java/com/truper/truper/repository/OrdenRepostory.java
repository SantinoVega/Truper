package com.truper.truper.repository;

import com.truper.truper.entity.OrdenEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdenRepostory extends JpaRepository<OrdenEntity,Long> {
}

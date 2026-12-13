package com.snl.ecommerce.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import com.snl.ecommerce.entity.ErrorCollection;

public interface ErrorCollectionRepository extends JpaRepository<ErrorCollection, String>, JpaSpecificationExecutor<ErrorCollection> {}


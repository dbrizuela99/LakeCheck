package com.dbrizuela.lakecheck;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LakeRepository extends JpaRepository<Lake, Long> {
}

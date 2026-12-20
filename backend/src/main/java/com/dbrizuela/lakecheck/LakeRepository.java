package com.dbrizuela.lakecheck;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// talks to the DB
@Repository
public interface LakeRepository extends JpaRepository<Lake, Long> {
}

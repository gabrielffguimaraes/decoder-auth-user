package com.gabriel.authuser.repository;

import com.gabriel.authuser.model.TestDB;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestDBRepository extends JpaRepository<TestDB,Integer> {
}

package com.example.dhruviTest.dhruviTest.Repository;

import com.example.dhruviTest.dhruviTest.Entities.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestRepository extends JpaRepository<Test,String> {
}

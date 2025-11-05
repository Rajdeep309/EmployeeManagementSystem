package com.example.EmployeeManagementSystem.repository;

import com.example.EmployeeManagementSystem.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface RepositoryEmployee extends JpaRepository<Employee,Integer> {
    @Modifying
    @Transactional
    @Query(value = "UPDATE employees SET first_name = :first_name, last_name = :last_name, email = :email WHERE id = :id", nativeQuery = true)
    int updateEmployeePartially(@Param("id") int id,
                                @Param("first_name") String first_name,
                                @Param("last_name") String last_name,
                                @Param("email") String email);

}




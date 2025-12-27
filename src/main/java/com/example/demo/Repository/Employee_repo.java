package com.example.demo.Repository;

import com.example.demo.Model.Employee;
import org.hibernate.boot.archive.internal.JarProtocolArchiveDescriptor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Employee_repo extends JpaRepository<Employee,Long> {

}

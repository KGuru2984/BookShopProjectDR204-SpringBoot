package com.online.bookshop.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.online.bookshop.entity.RoleMasterEntity;

@Repository
public interface RoleMasterRepository extends JpaRepository<RoleMasterEntity, Integer> 
{
	// save method from JPARepository will be called
	// Save method will do below things
	// 1. Will convert the Java object into and insert statement
	// 2. Will execute the statement at DB Level with transaction.
}

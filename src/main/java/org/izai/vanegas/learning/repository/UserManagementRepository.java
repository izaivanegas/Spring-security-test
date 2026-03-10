package org.izai.vanegas.learning.repository;

import org.izai.vanegas.learning.model.UserAccount;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserManagementRepository extends JpaRepository<UserAccount,Long> {


}

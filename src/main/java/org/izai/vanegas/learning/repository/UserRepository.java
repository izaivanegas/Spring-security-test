package org.izai.vanegas.learning.repository;

import org.izai.vanegas.learning.model.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<UserAccount, Long> {

    UserAccount findByUsername(String username);
    

}

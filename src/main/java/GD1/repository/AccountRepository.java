package GD1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import GD1.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Integer> {

    Account findByUsernameAndPassword(String username, String password);

    Account findByUsername(String username);

    boolean existsByUsername(String username);
    
}

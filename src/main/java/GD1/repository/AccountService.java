package GD1.repository;

import java.util.List;
import GD1.entity.Account;

public interface AccountService {

    List<Account> findAll();

    Account findById(Integer id);

    Account create(Account entity);

    void update(Account entity);

    void deleteById(Integer id);

    boolean existsById(Integer id);

    Account login(String username, String password);

    boolean existsByUsername(String username);

    // ✅ THÊM DÒNG NÀY
    Account findByUsername(String username);
}

package GD1.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import GD1.entity.Account;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    AccountRepository accRepo;

    @Override
    public List<Account> findAll() {
        return accRepo.findAll();
    }

    @Override
    public Account findById(Integer id) {
        return accRepo.findById(id).orElse(null);
    }

    @Override
    public Account create(Account entity) {
        return accRepo.save(entity);
    }

    @Override
    public void update(Account entity) {
        accRepo.save(entity);
    }

    @Override
    public void deleteById(Integer id) {
        accRepo.deleteById(id);
    }

    @Override
    public boolean existsById(Integer id) {
        return accRepo.existsById(id);
    }

    @Override
    public Account login(String username, String password) {
        return accRepo.findByUsernameAndPassword(username, password);
    }

    @Override
    public boolean existsByUsername(String username) {
        return accRepo.existsByUsername(username);
    }

    // 🔹 HỖ TRỢ AUTO LOGIN / CHECK USERNAME
    public Account findByUsername(String username) {
        return accRepo.findByUsername(username);
    }
}

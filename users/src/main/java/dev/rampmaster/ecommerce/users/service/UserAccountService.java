package dev.rampmaster.ecommerce.users.service;

import dev.rampmaster.ecommerce.users.model.UserAccount;
import dev.rampmaster.ecommerce.users.repository.UserAccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutionException;

@Service
public class UserAccountService {

    private final UserAccountRepository repository;

    public UserAccountService(UserAccountRepository repository) {
        this.repository = repository;
    }

    public List<UserAccount> findAll() throws ExecutionException, InterruptedException {
        return repository.findAll();
    }

    public Optional<UserAccount> findById(String id) throws ExecutionException, InterruptedException {
        return repository.findById(id);
    }

    public UserAccount create(UserAccount entity) throws ExecutionException, InterruptedException {
        entity.setId(null);
        return repository.save(entity);
    }

    public Optional<UserAccount> update(String id, UserAccount entity) throws ExecutionException, InterruptedException {
        if (!repository.existsById(id)) {
            return Optional.empty();
        }
        entity.setId(null);
        return Optional.of(repository.save(entity));
    }

    public boolean delete(String id) throws ExecutionException, InterruptedException {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}
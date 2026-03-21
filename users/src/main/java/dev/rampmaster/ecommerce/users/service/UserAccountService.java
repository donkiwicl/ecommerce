package dev.rampmaster.ecommerce.users.service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutionException;

import org.springframework.stereotype.Service;

import dev.rampmaster.ecommerce.users.model.UserAccount;
import dev.rampmaster.ecommerce.users.repository.UserAccountRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@Service
public class UserAccountService {

    private final UserAccountRepository repository;

    public UserAccountService(UserAccountRepository repository) {
        this.repository = repository;
    }

    @CircuitBreaker(name = "firestoreService", fallbackMethod = "fallbackFindAll")
    @Retry(name = "firestoreService")
    public List<UserAccount> findAll() throws ExecutionException, InterruptedException {
        return repository.findAll();
    }

    @CircuitBreaker(name = "firestoreService", fallbackMethod = "fallbackFindById")
    @Retry(name = "firestoreService")
    public Optional<UserAccount> findById(String id) throws ExecutionException, InterruptedException {
        return repository.findById(id);
    }

    @CircuitBreaker(name = "firestoreService", fallbackMethod = "fallbackCreate")
    @Retry(name = "firestoreService")
    public UserAccount create(UserAccount entity) throws ExecutionException, InterruptedException {
        entity.setId(null);
        return repository.save(entity);
    }

    @CircuitBreaker(name = "firestoreService", fallbackMethod = "fallbackUpdate")
    @Retry(name = "firestoreService")
    public Optional<UserAccount> update(String id, UserAccount entity) throws ExecutionException, InterruptedException {
        if (!repository.existsById(id)) return Optional.empty();
        entity.setId(null);
        return Optional.of(repository.save(entity));
    }

    @CircuitBreaker(name = "firestoreService", fallbackMethod = "fallbackDelete")
    @Retry(name = "firestoreService")
    public boolean delete(String id) throws ExecutionException, InterruptedException {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }

    public List<UserAccount> fallbackFindAll(Exception ex) {
        return List.of();
    }

    public Optional<UserAccount> fallbackFindById(String id, Exception ex) {
        return Optional.empty();
    }

    public UserAccount fallbackCreate(UserAccount entity, Exception ex) {
        return null;
    }

    public Optional<UserAccount> fallbackUpdate(String id, UserAccount entity, Exception ex) {
        return Optional.empty();
    }

    public boolean fallbackDelete(String id, Exception ex) {
        return false;
    }
}
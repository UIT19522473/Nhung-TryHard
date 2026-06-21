package service;

import io.vertx.core.Future;
import model.Account;
import repository.AccountRepository;

import javax.inject.Inject;
import java.util.List;

public class AccountServiceImpl implements IAccountService {

    private final AccountRepository repository;

    @Inject
    public AccountServiceImpl(
            AccountRepository repository
    ) {
        this.repository = repository;
    }

    @Override
    public Future<Account> create(Account account) {
        return repository.create(account);
    }

    @Override
    public Future<List<Account>> findAll() {
        return repository.findAll();
    }

    @Override
    public Future<Account> findById(Integer id) {
        return repository.findById(id);
    }

    @Override
    public Future<Void> delete(Integer id) {
        return repository.delete(id);
    }
}
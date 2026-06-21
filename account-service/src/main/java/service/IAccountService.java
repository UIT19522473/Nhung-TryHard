package service;

import io.vertx.core.Future;
import model.Account;

import java.util.List;

public interface IAccountService {

    Future<Account> create(Account account);

    Future<List<Account>> findAll();

    Future<Account> findById(Integer id);

    Future<Void> delete(Integer id);
}
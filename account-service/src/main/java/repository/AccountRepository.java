package repository;

import io.vertx.core.Future;
import io.vertx.core.Promise;
import io.vertx.sqlclient.*;
import model.Account;

import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;

public class AccountRepository {

    private final Pool pool;

    @Inject
    public AccountRepository(Pool pool) {
        this.pool = pool;
    }

    public Future<Account> create(Account account) {

        Promise<Account> promise = Promise.promise();

        pool.preparedQuery(
                        "INSERT INTO account(name,email) VALUES($1,$2) RETURNING id")
                .execute(
                        Tuple.of(
                                account.getName(),
                                account.getEmail()
                        ),
                        ar -> {

                            if (ar.succeeded()) {

                                Row row = ar.result().iterator().next();

                                account.setId(row.getInteger("id"));

                                promise.complete(account);

                            } else {
                                promise.fail(ar.cause());
                            }
                        });

        return promise.future();
    }

    public Future<List<Account>> findAll() {

        Promise<List<Account>> promise = Promise.promise();

        pool.query("SELECT id,name,email FROM account")
                .execute(ar -> {

                    if (ar.failed()) {
                        promise.fail(ar.cause());
                        return;
                    }

                    List<Account> accounts = new ArrayList<>();

                    for (Row row : ar.result()) {

                        accounts.add(
                                new Account(
                                        row.getInteger("id"),
                                        row.getString("name"),
                                        row.getString("email")
                                )
                        );
                    }

                    promise.complete(accounts);
                });

        return promise.future();
    }

    public Future<Account> findById(Integer id) {

        Promise<Account> promise = Promise.promise();

        pool.preparedQuery(
                        "SELECT id,name,email FROM account WHERE id=$1")
                .execute(
                        Tuple.of(id),
                        ar -> {

                            if (ar.failed()) {
                                promise.fail(ar.cause());
                                return;
                            }

                            if (!ar.result().iterator().hasNext()) {
                                promise.complete(null);
                                return;
                            }

                            Row row = ar.result().iterator().next();

                            promise.complete(
                                    new Account(
                                            row.getInteger("id"),
                                            row.getString("name"),
                                            row.getString("email")
                                    )
                            );
                        });

        return promise.future();
    }

    public Future<Void> delete(Integer id) {

        Promise<Void> promise = Promise.promise();

        pool.preparedQuery(
                        "DELETE FROM account WHERE id=$1")
                .execute(
                        Tuple.of(id),
                        ar -> {

                            if (ar.succeeded()) {
                                promise.complete();
                            } else {
                                promise.fail(ar.cause());
                            }
                        });

        return promise.future();
    }
}
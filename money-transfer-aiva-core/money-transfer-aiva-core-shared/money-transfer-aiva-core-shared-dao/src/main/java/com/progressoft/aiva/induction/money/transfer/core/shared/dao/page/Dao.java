package com.progressoft.aiva.induction.money.transfer.core.shared.dao.page;

import com.progressoft.aiva.induction.money.transfer.core.shared.identity.Identity;

import java.util.List;
import java.util.Optional;

/**
 * @author By **Saif Al-Naimat**
 * @at **15:39, Monday, 4/27/26**
 */
public interface Dao<T extends Identity, C extends Creator<T>, U extends Updater<T>> {
    T save(T entity);

    Optional<T> find(String uuid);

    List<T> findAll();

    C creator();

    U updater(T identity);
}

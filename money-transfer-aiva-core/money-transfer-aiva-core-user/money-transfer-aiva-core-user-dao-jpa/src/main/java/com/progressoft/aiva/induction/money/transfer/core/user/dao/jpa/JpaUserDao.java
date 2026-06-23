package com.progressoft.aiva.induction.money.transfer.core.user.dao.jpa;

import com.progressoft.aiva.induction.money.transfer.core.user.dao.UserDao;
import com.progressoft.aiva.induction.money.transfer.core.user.entity.User;
import com.progressoft.aiva.induction.money.transfer.core.user.identity.UserIdentity;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@RequiredArgsConstructor
public class JpaUserDao implements UserDao {

    private final UserRepository userRepository;

    @Override
    public UserIdentity save(UserIdentity entity) {
        return userRepository.save((User)entity);
    }

    @Override
    public Optional<UserIdentity> find(String uuid) {
        return userRepository.findById(uuid)
                .map(Function.identity());
    }

    @Override
    public List<UserIdentity> findAll() {
        return List.copyOf(userRepository.findAll());
    }

    @Override
    public Optional<UserIdentity> findByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(Function.identity());
    }
}

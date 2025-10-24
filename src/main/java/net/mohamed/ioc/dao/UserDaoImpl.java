package net.mohamed.ioc.dao;

import org.springframework.stereotype.Repository;

@Repository("dao")
public class UserDaoImpl implements UserDao {
    @Override
    public double getValue() {
        return 0;
    }
}

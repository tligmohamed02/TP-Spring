package net.mohamed.ioc.service;

import lombok.AllArgsConstructor;
import net.mohamed.ioc.dao.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("service")
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao dao;


    @Override
    public double calcul() {
        double data = dao.getValue();
        return data * 2;
    }



    public void setDao(UserDao dao) {
        this.dao = dao;
    }
}

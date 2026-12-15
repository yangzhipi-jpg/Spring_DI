package com.zack.dao.impl;

import com.zack.dao.UserDao;

public class UserDaoImpl implements UserDao {
    private String connectionDrive;
    private int ConnNum;

    public UserDaoImpl(String connectionDrive, int connNum) {
        this.connectionDrive = connectionDrive;
        ConnNum = connNum;
    }

    @Override
    public void sum() {
        System.out.println("userDao sum()  "+connectionDrive+"  "+ConnNum);
    }
}

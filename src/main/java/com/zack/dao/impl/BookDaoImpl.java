package com.zack.dao.impl;

import com.zack.dao.BookDao;

public class BookDaoImpl implements BookDao {

    public BookDaoImpl() {
        System.out.println("我是臭傻逼hsh   。");
    }

    @Override
    public void add() {
        System.out.println("bookDao add()");
    }
}

package com.zack.dao.impl;

import com.zack.dao.BookDao;

public class BookDaoImpl implements BookDao {

    @Override
    public void add() {
        System.out.println("bookDao add()");
    }
}

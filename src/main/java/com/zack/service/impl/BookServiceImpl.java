package com.zack.service.impl;

import com.zack.dao.BookDao;
import com.zack.dao.UserDao;
import com.zack.service.BookService;

public class BookServiceImpl implements BookService {
    private BookDao bookDao;
    private UserDao userDao;

    public BookServiceImpl(BookDao bookDao,UserDao userDao) {
        this.bookDao = bookDao;
        this.userDao=userDao;
        System.out.println("贺帅告    。");
    }

    @Override
    public void save() {
        System.out.println("bookService save()");
        bookDao.add();
        userDao.sum();
    }
}

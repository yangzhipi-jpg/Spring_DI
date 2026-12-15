package com.zack.service.impl;

import com.zack.dao.BookDao;
import com.zack.service.BookService;

public class BookServiceImpl implements BookService {
    private BookDao bookDao;

    public BookServiceImpl(BookDao bookDao) {
        this.bookDao = bookDao;
        System.out.println("贺帅告    。");
    }

    @Override
    public void save() {
        System.out.println("bookService save()");
        bookDao.add();
    }
}

package com.zack.service.impl;

import com.zack.service.BookService;

public class BookServiceImpl implements BookService {


    @Override
    public void save() {
        System.out.println("bookService save()");
    }
}

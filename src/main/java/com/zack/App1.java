package com.zack;

import com.zack.service.BookService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App1 {

    public static void main(String[] args) {
        ApplicationContext app =new ClassPathXmlApplicationContext("applicationContext.xml");
        BookService bookService = (BookService) app.getBean("bookService");
        bookService.save();
    }
}

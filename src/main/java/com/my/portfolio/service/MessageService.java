package com.my.portfolio.service;

import com.my.portfolio.entity.Message;

import java.util.List;

public interface MessageService {

    // find all messages
    List<Message> findAll();

    // saving the message
    void saveMessage(Message theMessage);

    // deleting the message
    void deleteById(int theId);

}

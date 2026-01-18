package com.my.portfolio.service;

import com.my.portfolio.dao.MessageRepository;
import com.my.portfolio.entity.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageServiceImpl implements MessageService{

    // Declare the MessageRepository field
    private MessageRepository theMessageRepository;

    // Constructor injection
    @Autowired
    public MessageServiceImpl(MessageRepository theMessageRepository){
        this.theMessageRepository = theMessageRepository;
    }

    @Override
    public List<Message> findAll() {

        return theMessageRepository.findAll();
    }

    @Override
    public void saveMessage(Message theMessage) {
        theMessageRepository.save(theMessage);

    }

    @Override
    public void deleteById(int theId) {

        theMessageRepository.deleteById(theId);
    }
}

package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Message;
import com.example.entity.Account;

import com.example.exception.BadRequestException;
import com.example.repository.AccountRepository;
import com.example.repository.MessageRepository;

@Service
public class MessageService {
    private MessageRepository messageRepository;
    private AccountRepository accountRepository;
    @Autowired
    public MessageService(MessageRepository messageRepository, AccountRepository accountRepository) {
        this.messageRepository = messageRepository;
        this.accountRepository = accountRepository;
    }

    public Message createMessage(Message message) {
        Optional<Account> realAccount = accountRepository.findById(message.getPostedBy());
        final String messageText = message.getMessageText();

        if(messageText == null || messageText.isBlank()) {
            throw new BadRequestException("Message can't be empty");
        }
        if(messageText.length() > 255) {
            throw new BadRequestException("Message length should be 255 characters");
        }
        if(realAccount.isEmpty()) {
            throw new BadRequestException("Invalid posted by id");
        }
        return messageRepository.save(message);
    }

    public List<Message> getMessages() {
        return messageRepository.findAll();
    }

    public Message getMessageById(int messageId) {
        Optional<Message> optionalMessage = messageRepository.findById(messageId);
        if(optionalMessage.isPresent()) {
            return optionalMessage.get();
        }
        return null;
    }

    public int deleteMessage(int messageId) {
        Optional<Message> optionalMessage = messageRepository.findById(messageId);
        if(optionalMessage.isPresent()) {
            messageRepository.delete(optionalMessage.get());
            return 1;
        }
        return 0;
    }

    public int updateMessage(int messageId, Message newMessage) {
        Optional<Message> optionalMessage = messageRepository.findById(messageId);
        if(optionalMessage.isPresent()) {
            final String messageText = newMessage.getMessageText();
            if(messageText == null || messageText.isBlank() || messageText.length() > 255) {
                throw new BadRequestException("Invalid message");
            }
            newMessage.setMessageText(messageText);
            messageRepository.save(newMessage);
            return 1;
        }
        throw new BadRequestException("Invalid message Id");
    }

    public List<Message> getMessagesByAccount(int accountId) {
        return messageRepository.findMessagesByPostedBy(accountId);
    }

}

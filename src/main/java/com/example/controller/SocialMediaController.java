package com.example.controller;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.entity.Account;
import com.example.entity.Message;
import com.example.exception.BadRequestException;
import com.example.service.AccountService;
import com.example.service.MessageService;
/**
 * TODO: You will need to write your own endpoints and handlers for your controller using Spring. The endpoints you will need can be
 * found in readme.md as well as the test cases. You be required to use the @GET/POST/PUT/DELETE/etc Mapping annotations
 * where applicable as well as the @ResponseBody and @PathVariable annotations. You should
 * refer to prior mini-project labs and lecture materials for guidance on how a controller may be built.
 */
@Controller
public class SocialMediaController {

    private AccountService accountService;
    private MessageService messageService;

    public SocialMediaController(AccountService accountService, MessageService messageService) {
        this.accountService = accountService;
        this.messageService = messageService;
    }

    @PostMapping("/register")
    public @ResponseBody Account register(@RequestBody Account newAccount) {
        return accountService.register(newAccount);
    }

    @PostMapping("/login")
    public @ResponseBody Account login(@RequestBody Account account) {
        return accountService.login(account);
    }

    @PostMapping("/messages")
    public @ResponseBody Message createMessage(@RequestBody Message message) {
        return messageService.createMessage(message);
    }

    @GetMapping("/messages")
    public @ResponseBody List<Message> getMessages() {
        return messageService.getMessages();
    }

    @GetMapping("/messages/{messageId}")
    public @ResponseBody Message getMessageById(@PathVariable int messageId) {
        return messageService.getMessageById(messageId);
    }

    @DeleteMapping("/messages/{messageId}")
    public @ResponseBody Integer deleteMessage(@PathVariable int messageId) {
        int rowsUpdated = messageService.deleteMessage(messageId);
        return rowsUpdated == 1 ? 1 : null;
    }

    @PatchMapping("/messages/{messageId}")
    public @ResponseBody Integer updateMessage(@PathVariable int messageId, @RequestBody Message newMessage) {
        int rowsUpdated = messageService.updateMessage(messageId, newMessage);
        return rowsUpdated == 1 ? 1 : null;
    }

    @GetMapping("/accounts/{accountId}/messages")
    public @ResponseBody List<Message> getMessagesByAccount(@PathVariable int accountId) {
        return messageService.getMessagesByAccount(accountId);
    }
}

package Controller;

import io.javalin.Javalin;
import io.javalin.http.Context;
import Model.Account;
import Model.Message;
import Service.SocialMediaS;
import java.util.List;


public class SocialMediaController {
   
     SocialMediaS Service = new SocialMediaS();

    public Javalin startAPI() {
        Javalin app = Javalin.create();
        
        // Account Endpoints
    app.post("/register", this::handleRegister);
    app.post("/login", this::handleLogin);
    app.post("/messages", this::handleCreateMessage);
    app.get("/messages", this::handleGetAllMessages);
    app.get("/messages/{message_id}", this::handleGetMessageById);
    app.delete("/messages/{message_id}", this::handleDeleteMessage);
    app.patch("/messages/{message_id}", this::handleUpdateMessageText);
    app.get("/accounts/{account_id}/messages", this::handleGetMessagesByUser);


        return app;
    }

   

    // Register new user
    private void handleRegister(Context ctx) {
        Account acc = ctx.bodyAsClass(Account.class);
        Account created = Service.register(acc);
        if (created != null) {
            ctx.json(created);
        } else {
            ctx.status(400);
        }
    }

    
    private void handleLogin(Context ctx) {
        Account acc = ctx.bodyAsClass(Account.class);
        Account loggedIn = Service.login(acc);
        if (loggedIn != null) {
            ctx.json(loggedIn);
        } else {
            ctx.status(401);
        }
    }


    private void handleCreateMessage(Context ctx) {
        Message msg = ctx.bodyAsClass(Message.class);
        Message created = Service.createMessage(msg);
        if (created != null) {
            ctx.json(created);
        } else {
            ctx.status(400);
        }
    }


    private void handleGetAllMessages(Context ctx) {
        List<Message> messages = Service.getAllMessages();
        ctx.json(messages);
    }

    
    private void handleGetMessageById(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("message_id"));
        Message msg = Service.getMessageById(id);
        if (msg != null) {
            ctx.json(msg);
        } else {
            ctx.status(200).result("");  
        }
    }

    
    private void handleDeleteMessage(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("message_id"));
        Message deleted = Service.deleteMessage(id);
        if (deleted != null) {
            ctx.json(deleted);
        } else {
            ctx.status(200).result("");  
        }
    }

    
    private void handleUpdateMessageText(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("message_id"));
        String newText = ctx.bodyAsClass(Message.class).getMessage_text();
        Message updated = Service.updateMessageText(id, newText);
        if (updated != null) {
            ctx.json(updated);
        } else {
            ctx.status(400);
        }
    }

    
    private void handleGetMessagesByUser(Context ctx) {
        int accountId = Integer.parseInt(ctx.pathParam("account_id"));
        List<Message> messages = Service.getMessagesByUser(accountId);
        ctx.json(messages);
    }
}
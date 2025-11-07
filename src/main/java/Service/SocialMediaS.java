package Service;

import DAO.AccountDAO;
import DAO.MessageDAO;
import Model.Account;
import Model.Message;

import java.util.List;

public class SocialMediaS {

    private AccountDAO accountDAO = new AccountDAO();
    private MessageDAO messageDAO = new MessageDAO();

    public Account register(Account account) {
        if (account.getUsername() == null || account.getUsername().isBlank()) return null;
        if (account.getPassword() == null || account.getPassword().length() < 4) return null;
        if (accountDAO.getAccountByUsername(account.getUsername()) != null) return null;

        return accountDAO.insertAccount(account);
    }

    public Account login(Account account) {
        return accountDAO.getAccountByUsernameAndPassword(account.getUsername(), account.getPassword());
    }

    public Message createMessage(Message message) {
    if (message.getMessage_text() == null || message.getMessage_text().isBlank() ||
        message.getMessage_text().length() > 255) return null;

    Account user = accountDAO.getAccountById(message.getPosted_by());
    if (user == null) return null;

    return messageDAO.insertMessage(message);
}

    public List<Message> getAllMessages() {
        return messageDAO.getAllMessages();
    }

    public Message getMessageById(int id) {
        return messageDAO.getMessageById(id);
    }

    public Message deleteMessage(int id) {
        return messageDAO.deleteMessageById(id);
    }

    public Message updateMessageText(int id, String newText) {
        if (newText == null || newText.isBlank() || newText.length() > 255) return null;

        return messageDAO.updateMessageText(id, newText);
    }

    public List<Message> getMessagesByUser(int accountId) {
        return messageDAO.getMessagesByUserId(accountId);
    }
}
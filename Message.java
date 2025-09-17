package SS11_ex06;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Message {
    // Fields
    private String sender;
    private String content;
    private LocalDateTime date;

    // Constructor

    public Message() {
    }

    public Message(String sender, String content, LocalDateTime date) {
        this.sender = sender;
        this.content = content;
        this.date = date;
    }
// Method

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    @Override
    public String toString() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return "["+ date.format(dtf) +"]" + "Người gửi: " + sender + ", " + "Nội dung: " + content;

    }
}

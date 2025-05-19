package entities;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "message",
        uniqueConstraints = @UniqueConstraint(columnNames = {"sender_id", "receiver_id", "send_time"}))
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "message_id")
    private Integer messageId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sender_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_message_sender"))
    private BankEmployee sender;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "receiver_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_message_receiver"))
    private BankEmployee receiver;

    @Column(name = "send_time", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date sendTime;

    @Column(name = "text", nullable = false, columnDefinition = "TEXT")
    private String text;

    // Геттеры и сеттеры

    public Integer getMessageId() {
        return messageId;
    }

    public void setMessageId(Integer messageId) {
        this.messageId = messageId;
    }

    public BankEmployee getSender() {
        return sender;
    }

    public void setSender(BankEmployee sender) {
        this.sender = sender;
    }

    public BankEmployee getReceiver() {
        return receiver;
    }

    public void setReceiver(BankEmployee receiver) {
        this.receiver = receiver;
    }

    public Date getSendTime() {
        return sendTime;
    }

    public void setSendTime(Date sendTime) {
        this.sendTime = sendTime;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}

package Booking.Appointment.Service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Booking.Appointment.model.Message;
import Booking.Appointment.model.User;
import Booking.Appointment.repository.MessageRepository;

@Service
public class MessageService {

    private static final Logger logger = LoggerFactory.getLogger(MessageService.class);

    @Autowired
    private MessageRepository messageRepository;

    public Message sendMessage(User sender, User receiver, String messageText) {
        logger.info("Sending message from {} to {}", sender.getUsername(), receiver.getUsername());
        Message message = new Message(sender, receiver, messageText);
        return messageRepository.save(message);
    }

    public List<Message> getMessagesForUser(User user) {
        logger.info("Fetching messages for user {}", user.getUsername());
        return messageRepository.findBySenderOrReceiver(user, user);
    }
}
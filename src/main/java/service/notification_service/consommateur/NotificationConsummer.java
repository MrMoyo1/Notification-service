package service.notification_service.consommateur;
import service.notification_service.config.RabbitMQConfig;
import service.notification_service.model.NotificationEvent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;


@Service
public class NotificationConsummer {
    private static final Logger logger = LoggerFactory.getLogger(NotificationConsummer.class);

    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void receiveNotification(NotificationEvent event) {
        logger.info(" Notification reçue: {}", event);
        
        // Traitement de la notification
        processNotification(event);
    }

    private void processNotification(NotificationEvent event) {
        // Logique métier pour traiter la notification
        logger.info("Traitement de la notification pour: {}", event.getRecipient());
        logger.info("Message: {}", event.getMessage());
        logger.info("Type: {}", event.getType());
        
        // Ici vous pouvez ajouter votre logique:
        // - Envoyer un email
        // - Envoyer un SMS
        // - Enregistrer dans une base de données
        // - Etc.
    }
}

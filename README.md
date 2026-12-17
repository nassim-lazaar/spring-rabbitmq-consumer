# Spring Boot RabbitMQ Consumer

Ce projet est un microservice Consommateur (Consumer) développé avec Spring Boot et RabbitMQ. Il écoute la queue RabbitMQ et traite les messages JSON reçus.

## Technologies utilisées
- Java 17
- Spring Boot
- Spring AMQP (RabbitMQ)
- Lombok
- Jackson (Conversion JSON)

## Configuration
Le service se connecte à RabbitMQ sur `localhost:5672` et écoute la file d'attente configurée.

Fichier `application.properties` :
```properties
spring.application.name=spring-rabbitmq-consumer
spring.rabbitmq.addresses=localhost:5672
```

## Fonctionnement
Le composant `MessageListener` utilise l'annotation `@RabbitListener` pour récupérer et afficher automatiquement les objets `CustomMessage` reçus depuis la queue `2ite_micro_message_queue`.

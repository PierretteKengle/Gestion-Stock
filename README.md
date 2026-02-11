Architecture simplifiée

Store (Producer) → Kafka → Stock (Consumer)



# 📦 Stock Service

## Description

Stock est une application Spring Boot permettant :

- La gestion des produits
- L’incrémentation et la décrémentation du stock
- La réception des commandes envoyées par Store

Stock joue le rôle de **Consumer Kafka**.

---

## 🔄 Fonctionnement

1. Store envoie une commande via Kafka
2. Stock écoute le topic `commandes`
3. À la réception du message, le stock est mis à jour
4. Les quantités des produits sont décrémentées

---

## 📦 Rôle de Kafka

Kafka permet de recevoir les commandes envoyées par Store.

Stock est abonné au topic :

commandes


Grâce à l’annotation :

```java
@KafkaListener(topics = "commandes", groupId = "stock-service")

📄 Notion de DTO

Stock reçoit un objet CommandeMessage.

Ce DTO contient :

l’id de la commande

l’email du client

la date

la liste des produits

Le DTO permet d’échanger des données sans dépendre de la structure interne du service Store.

⚙️ Configuration importante

Pour gérer LocalDateTime, il faut ajouter la dépendance :

jackson-datatype-jsr310

🚀 Lancer l'application

Lancer Kafka :

docker-compose up -d


Lancer l’application :

mvn spring-boot:run
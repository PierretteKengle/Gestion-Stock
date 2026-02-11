package com.example.stock.service;

import com.example.stock.dto.CommandeMessage;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service
public class KafkaConsumerService {
    private final StockService stockService;

    public KafkaConsumerService(StockService stockService){
        this.stockService = stockService;
    }

    @KafkaListener(topics = "commandes", groupId = "stock-service")
    public void consommerCommande(CommandeMessage message){
        System.out.println("Reception de la commande" +message.getCommandeId());
        stockService.traiterCommande(message);
    }
}

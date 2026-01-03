package com.socket.socket.impl;

import com.socket.socket.WebSocketMessageBroker;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Slf4j
@Service
@AllArgsConstructor
public class WebSocketMessageBrokerImpl implements WebSocketMessageBroker {
    @Autowired
    private final SimpMessagingTemplate simpMessagingTemplate;
    private final ExecutorService executors = Executors.newFixedThreadPool(10);

    @Override
    public void broadCast(String topic, Object data) {
        CompletableFuture.runAsync(() -> simpMessagingTemplate.convertAndSend(topic, data), executors)
                .whenComplete((unused, throwable) -> {
                    if (Objects.isNull(throwable)) {
                        log.info("data send at topic {}", topic);
                    }
                }).exceptionally(throwable -> {
                    log.info("error");
                    return null;
                });
    }

}

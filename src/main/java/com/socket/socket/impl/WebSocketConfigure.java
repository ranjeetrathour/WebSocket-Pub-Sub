package com.socket.socket.impl;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketTransportRegistration;

import static com.socket.constant.Constants.TOPIC;
import static com.socket.constant.Constants.WEB_SOCKET_ENDPOINT;

@EnableWebSocketMessageBroker
@Configuration
public class WebSocketConfigure implements WebSocketMessageBrokerConfigurer {

    /**
     * This method basically tells the server that if any frontend client subscribes
     * to a specific topic (like /topic/weather), the server should send messages
     * to all those subscribed clients.
     * enableSimpleBroker("/topic") → creates a simple in-memory broker that handles
     * broadcasting messages to clients who are subscribed to topics.
     */
    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker(TOPIC);
    }

    /**
     * This method defines the **WebSocket/SockJS endpoint URL** that frontend clients will use to connect.
     * addEndpoint("/app-socket") → the URL that frontend JS/SockJS clients connect to.
     * setAllowedOrigins("*") → allows connections from all origins (for CORS).
     * withSockJS() → enables SockJS fallback if the browser does not support WebSocket.
     * setHeartbeatTime(5) → sends a heartbeat every 5ms to keep the connection alive.
     * In short → this exposes a URL that the frontend can use to open a connection to the server.
     */
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint(WEB_SOCKET_ENDPOINT)
                .setAllowedOrigins("*")
                .withSockJS()
                .setHeartbeatTime(5);
    }

    /**
     * This method sets **transport-level settings** for WebSocket/SockJS connections.
     * setMessageSizeLimit(1024) → limits the maximum size of a message to 1024 bytes.
     * setSendTimeLimit(1000) → sets the maximum time allowed to send a message (1000ms here).
     * In short → this controls the performance and limits for sending/receiving messages,
     * but does not affect routing or topics.
     */
    @Override
    public void configureWebSocketTransport(WebSocketTransportRegistration registry) {
        registry.setMessageSizeLimit(1024)
                .setSendTimeLimit(1000);
    }

}

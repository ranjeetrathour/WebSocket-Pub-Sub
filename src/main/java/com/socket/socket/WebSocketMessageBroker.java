package com.socket.socket;

public interface WebSocketMessageBroker {
    void broadCast(String topic, Object data);
}

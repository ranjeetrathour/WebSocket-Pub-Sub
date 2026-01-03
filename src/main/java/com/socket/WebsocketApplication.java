package com.socket;

import com.socket.modle.SensorPayload;
import com.socket.socket.impl.WebSocketMessageBrokerImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

import static com.socket.constant.Constants.ATC_TOPIC_WEATHER;
import static com.socket.constant.Constants.SMETO_TOPIC_WEATHER;

@SpringBootApplication
@RestController
public class WebsocketApplication {

	public static void main(String[] args) {
		SpringApplication.run(WebsocketApplication.class, args);
	}



	@Bean
	public CommandLineRunner run(WebSocketMessageBrokerImpl broker) {
		return args -> {
			new Thread(() -> {
				while (true) {
                    SensorPayload payload = new SensorPayload("Sensor-1", LocalDateTime.now());
                    if (payload.getDateTime().getSecond()%2==0){
                        broker.broadCast(ATC_TOPIC_WEATHER,payload);
                    }else {
                        broker.broadCast(SMETO_TOPIC_WEATHER,payload);
                    }
					                }
			}, "SensorDataThread").start();
		};
	}

}

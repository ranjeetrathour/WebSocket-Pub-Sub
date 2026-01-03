package com.socket.modle;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class SensorPayload {
    private String sensorName;
    private LocalDateTime dateTime;
}

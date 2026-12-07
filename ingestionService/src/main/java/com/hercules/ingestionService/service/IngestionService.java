package com.hercules.ingestionService.service;

import com.hercules.ingestionService.dto.EnergyUsageDto;
import com.hercules.kafka.event.EnergyUsageEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class IngestionService {

    private final KafkaTemplate<String, EnergyUsageEvent> kafkaTemplate;

    public IngestionService(KafkaTemplate<String, EnergyUsageEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }


    public void ingestEnergyUsage(EnergyUsageDto energyUsageDto) {
        EnergyUsageEvent event = EnergyUsageEvent.builder()
                .deviceId(energyUsageDto.deviceId())
                .energyConsumed(energyUsageDto.energyConsumed())
                .timestamp(energyUsageDto.timestamp())
                .build();

        kafkaTemplate.send("energy-usage",event);
        log.info("Ingested Energy Usage Event:{}",event);
    }
}

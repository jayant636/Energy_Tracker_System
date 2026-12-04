package com.hercules.deviceService.service;

import com.hercules.deviceService.dto.DeviceDto;
import com.hercules.deviceService.entity.DeviceEntity;
import com.hercules.deviceService.exception.DeviceNotFoundException;
import com.hercules.deviceService.repository.DeviceRepository;
import org.springframework.stereotype.Service;

@Service
public class DeviceService {

    private final DeviceRepository deviceRepository;

    public DeviceService(DeviceRepository deviceRepository){
        this.deviceRepository = deviceRepository;
    }

    public DeviceDto getDeviceById(Long id) {
        DeviceEntity device = deviceRepository.findById(id).orElseThrow(()-> new DeviceNotFoundException("Device not found with this id"));
        return mapToDto(device);
    }

    private DeviceDto mapToDto(DeviceEntity device){
        DeviceDto dto = new DeviceDto();
        dto.setId(device.getId());
        dto.setName(device.getName());
        dto.setType(device.getType());
        dto.setLocation(device.getLocation());
        dto.setUserId(device.getUserId());
        return dto;
    }

    public DeviceDto createDevice(DeviceDto deviceDto) {
        DeviceEntity device = new DeviceEntity();
        device.setName(deviceDto.getName());
        device.setType(deviceDto.getType());
        device.setLocation(deviceDto.getLocation());
        device.setUserId(deviceDto.getUserId());

        final DeviceEntity savedDevice = deviceRepository.save(device);
        return mapToDto(savedDevice);
    }

    public DeviceDto updateService(Long id, DeviceDto deviceDto) {
        DeviceEntity existingDevice = deviceRepository.findById(id).orElseThrow(()-> new RuntimeException("Device doesn't exists with this id"));
        existingDevice.setName(deviceDto.getName());
        existingDevice.setType(deviceDto.getType());
        existingDevice.setLocation(deviceDto.getLocation());
        existingDevice.setUserId(deviceDto.getUserId());
        final DeviceEntity updatedDevice = deviceRepository.save(existingDevice);
        return mapToDto(updatedDevice);
    }

    public void deleteDevice(Long id) {
       if(!deviceRepository.existsById(id)){
           throw new DeviceNotFoundException("Device doesn't exists with this id");
       }
        deviceRepository.deleteById(id);
    }
}

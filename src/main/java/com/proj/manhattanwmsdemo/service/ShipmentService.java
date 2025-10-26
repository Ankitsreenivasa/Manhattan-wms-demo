package com.proj.manhattanwmsdemo.service;

import com.proj.manhattanwmsdemo.entity.Shipment;
import com.proj.manhattanwmsdemo.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepository;

    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }

    public Shipment getShipmentById(Long id) {
        return shipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shipment not found with id " + id));
    }

    public Shipment createShipment(Shipment shipment) {
        return shipmentRepository.save(shipment);
    }

    public Shipment updateShipment(Long id, Shipment updatedShipment) {
        Shipment shipment = getShipmentById(id);
        shipment.setCarrier(updatedShipment.getCarrier());
        shipment.setTrackingNumber(updatedShipment.getTrackingNumber());
        shipment.setShipDate(updatedShipment.getShipDate());
        shipment.setOrder(updatedShipment.getOrder());
        return shipmentRepository.save(shipment);
    }

    public void deleteShipment(Long id) {
        shipmentRepository.deleteById(id);
    }
}
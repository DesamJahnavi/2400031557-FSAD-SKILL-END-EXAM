package com.klef.fsad.exam.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository repo;

    public Shipment addShipment(Shipment s) {
        return repo.save(s);
    }

    public Shipment updateShipment(Integer id, Shipment s) {
        Optional<Shipment> opt = repo.findById(id);
        if(opt.isPresent()) {
            Shipment ship = opt.get();
            ship.setName(s.getName());
            ship.setDate(s.getDate());
            ship.setStatus(s.getStatus());
            return repo.save(ship);
        }
        return null;
    }
}
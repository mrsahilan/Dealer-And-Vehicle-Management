package com.dealership.service.impl;

import com.dealership.entity.Dealer;
import com.dealership.entity.Vehicle;
import com.dealership.repository.VehicleRepository;
import com.dealership.service.VehicleService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleServiceImpl implements VehicleService {

	private final VehicleRepository vehicleRepository;

	public VehicleServiceImpl(VehicleRepository vehicleRepository) {
		this.vehicleRepository = vehicleRepository;
	}

	@Override
	public Vehicle createVehicle(Vehicle vehicle) {
		return vehicleRepository.save(vehicle);
	}

	@Override
	public List<Vehicle> getAllVehicles() {
		return vehicleRepository.findAll();
	}

	@Override
	public Vehicle getVehicleById(Long id) {
		return vehicleRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Vehicle not found with ID: " + id));
	}

	@Override
	public Vehicle updateVehicle(Long id, Vehicle vehicle) {
		Vehicle existingVehicle = getVehicleById(id);
		existingVehicle.setModel(vehicle.getModel());
		existingVehicle.setPrice(vehicle.getPrice());
		existingVehicle.setStatus(vehicle.getStatus());
		existingVehicle.setDealer(vehicle.getDealer());
		return vehicleRepository.save(existingVehicle);
	}

	@Override
	public void deleteVehicle(Long id) {
		vehicleRepository.deleteById(id);
	}

	@Override
	public List<Vehicle> getVehiclesByPremiumDealers() {
		return vehicleRepository.findByDealer_SubscriptionType(Dealer.SubscriptionType.PREMIUM);
	}
}

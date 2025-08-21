package com.dealership.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dealership.entity.Dealer;
import com.dealership.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
	List<Vehicle> findByDealer_SubscriptionType(Dealer.SubscriptionType subscriptionType);
}

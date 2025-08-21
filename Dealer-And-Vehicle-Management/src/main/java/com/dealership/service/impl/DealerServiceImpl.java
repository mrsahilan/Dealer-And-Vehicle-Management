package com.dealership.service.impl;

import com.dealership.entity.Dealer;
import com.dealership.repository.DealerRepository;
import com.dealership.service.DealerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DealerServiceImpl implements DealerService {

	private final DealerRepository dealerRepository;

	public DealerServiceImpl(DealerRepository dealerRepository) {
		this.dealerRepository = dealerRepository;
	}

	@Override
	public Dealer createDealer(Dealer dealer) {
		return dealerRepository.save(dealer);
	}

	@Override
	public List<Dealer> getAllDealers() {
		return dealerRepository.findAll();
	}

	@Override
	public Dealer getDealerById(Long id) {
		return dealerRepository.findById(id).orElseThrow(() -> new RuntimeException("Dealer not found with ID: " + id));
	}

	@Override
	public Dealer updateDealer(Long id, Dealer dealer) {
		Dealer existingDealer = getDealerById(id);
		existingDealer.setName(dealer.getName());
		existingDealer.setEmail(dealer.getEmail());
		existingDealer.setSubscriptionType(dealer.getSubscriptionType());
		return dealerRepository.save(existingDealer);
	}

	@Override
	public void deleteDealer(Long id) {
		dealerRepository.deleteById(id);
	}
}

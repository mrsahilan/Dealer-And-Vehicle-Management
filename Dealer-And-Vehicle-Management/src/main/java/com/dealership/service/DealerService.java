package com.dealership.service;

import com.dealership.entity.Dealer;
import java.util.List;

public interface DealerService {

    Dealer createDealer(Dealer dealer);

    List<Dealer> getAllDealers();

    Dealer getDealerById(Long id);

    Dealer updateDealer(Long id, Dealer dealer);

    void deleteDealer(Long id);
}

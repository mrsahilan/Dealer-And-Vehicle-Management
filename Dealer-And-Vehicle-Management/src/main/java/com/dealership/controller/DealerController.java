package com.dealership.controller;

import com.dealership.entity.Dealer;
import com.dealership.exception.DealerNotFoundException;
import com.dealership.exception.InvalidDealerDataException;
import com.dealership.payload.ResponseMessage;
import com.dealership.service.DealerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dealers")
@Tag(name = "Dealer Management", description = "APIs for managing dealers in the dealership system")
public class DealerController {

	private final DealerService dealerService;

	public DealerController(DealerService dealerService) {
		this.dealerService = dealerService;
	}

	// CREATE DEALER
	@PostMapping
	@Operation(summary = "Create a new dealer", description = "This API is used to create a new dealer and save it into the database.")
	@ApiResponses({
			@ApiResponse(responseCode = "201", description = "Dealer created successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Dealer.class))),
			@ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content) })
	public ResponseEntity<ResponseMessage<Dealer>> createDealer(@RequestBody Dealer dealer) {
		if (dealer.getName() == null || dealer.getName().trim().isEmpty()) {
			throw new InvalidDealerDataException("Dealer name cannot be empty!");
		}
		Dealer savedDealer = dealerService.createDealer(dealer);
		return new ResponseEntity<>(
				new ResponseMessage<>(HttpStatus.CREATED, "Dealer created successfully!", savedDealer),
				HttpStatus.CREATED);
	}

	// GET ALL DEALERS
	@GetMapping
	@Operation(summary = "Get all dealers", description = "Fetches a list of all dealers available in the system.")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Successfully retrieved list of dealers", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Dealer.class))),
			@ApiResponse(responseCode = "404", description = "No dealers found", content = @Content) })
	public ResponseEntity<ResponseMessage<List<Dealer>>> getAllDealers() {
		List<Dealer> dealers = dealerService.getAllDealers();
		if (dealers.isEmpty()) {
			throw new DealerNotFoundException("No dealers found!");
		}
		return ResponseEntity.ok(new ResponseMessage<>(HttpStatus.OK, "Dealers fetched successfully!", dealers));
	}

	// GET DEALER BY ID
	@GetMapping("/{id}")
	@Operation(summary = "Get dealer by ID", description = "Fetches dealer details based on the provided dealer ID.")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Dealer found successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Dealer.class))),
			@ApiResponse(responseCode = "404", description = "Dealer not found", content = @Content) })
	public ResponseEntity<ResponseMessage<Dealer>> getDealerById(@PathVariable Long id) {
		Dealer dealer = dealerService.getDealerById(id);
		if (dealer == null) {
			throw new DealerNotFoundException("Dealer not found with ID: " + id);
		}
		return ResponseEntity.ok(new ResponseMessage<>(HttpStatus.OK, "Dealer fetched successfully!", dealer));
	}

	// UPDATE DEALER
	@PutMapping("/{id}")
	@Operation(summary = "Update dealer details", description = "Updates dealer information based on the provided dealer ID.")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Dealer updated successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Dealer.class))),
			@ApiResponse(responseCode = "404", description = "Dealer not found for update", content = @Content) })
	public ResponseEntity<ResponseMessage<Dealer>> updateDealer(@PathVariable Long id, @RequestBody Dealer dealer) {
		Dealer updatedDealer = dealerService.updateDealer(id, dealer);
		if (updatedDealer == null) {
			throw new DealerNotFoundException("Dealer not found for update with ID: " + id);
		}
		return ResponseEntity.ok(new ResponseMessage<>(HttpStatus.OK, "Dealer updated successfully!", updatedDealer));
	}

	// DELETE DEALER
	@DeleteMapping("/{id}")
	@Operation(summary = "Delete dealer", description = "Deletes a dealer from the system using the dealer ID.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Dealer deleted successfully", content = @Content),
			@ApiResponse(responseCode = "404", description = "Dealer not found for deletion", content = @Content) })
	public ResponseEntity<ResponseMessage<String>> deleteDealer(@PathVariable Long id) {
		dealerService.deleteDealer(id);
		return ResponseEntity.ok(new ResponseMessage<>(HttpStatus.OK, "Dealer deleted successfully!"));
	}
}

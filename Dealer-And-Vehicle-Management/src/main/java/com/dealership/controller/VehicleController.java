package com.dealership.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dealership.entity.Vehicle;
import com.dealership.exception.InvalidVehicleDataException;
import com.dealership.exception.VehicleNotFoundException;
import com.dealership.payload.ResponseMessage;
import com.dealership.service.VehicleService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/vehicles")
@Tag(name = "Vehicle Management", description = "APIs for managing vehicles in the dealership system")
public class VehicleController {

	private final VehicleService vehicleService;

	public VehicleController(VehicleService vehicleService) {
		this.vehicleService = vehicleService;
	}

	// ================= CREATE VEHICLE =================
	@PostMapping
	@Operation(summary = "Create a new vehicle", description = "Adds a new vehicle to the system")
	@ApiResponses({
			@ApiResponse(responseCode = "201", description = "Vehicle created successfully", content = @Content(schema = @Schema(implementation = Vehicle.class))),
			@ApiResponse(responseCode = "400", description = "Invalid vehicle data", content = @Content) })
	public ResponseEntity<ResponseMessage<Vehicle>> createVehicle(@RequestBody Vehicle vehicle) {
		if (vehicle.getModel() == null || vehicle.getModel().trim().isEmpty()) {
			throw new InvalidVehicleDataException("Vehicle name cannot be empty!");
		}
		Vehicle savedVehicle = vehicleService.createVehicle(vehicle);
		return new ResponseEntity<>(
				new ResponseMessage<>(HttpStatus.CREATED, "Vehicle created successfully!", savedVehicle),
				HttpStatus.CREATED);
	}

	// ================= GET ALL VEHICLES =================
	@GetMapping
	@Operation(summary = "Get all vehicles", description = "Fetches a list of all vehicles")
	public ResponseEntity<ResponseMessage<List<Vehicle>>> getAllVehicles() {
		List<Vehicle> vehicles = vehicleService.getAllVehicles();
		if (vehicles.isEmpty()) {
			throw new VehicleNotFoundException("No vehicles found!");
		}
		return ResponseEntity.ok(new ResponseMessage<>(HttpStatus.OK, "Vehicles fetched successfully!", vehicles));
	}

	// ================= GET VEHICLE BY ID =================
	@GetMapping("/{id}")
	@Operation(summary = "Get vehicle by ID", description = "Fetches details of a specific vehicle by ID")
	public ResponseEntity<ResponseMessage<Vehicle>> getVehicleById(@PathVariable Long id) {
		Vehicle vehicle = vehicleService.getVehicleById(id);
		if (vehicle == null) {
			throw new VehicleNotFoundException("Vehicle not found with ID: " + id);
		}
		return ResponseEntity.ok(new ResponseMessage<>(HttpStatus.OK, "Vehicle fetched successfully!", vehicle));
	}

	// ================= UPDATE VEHICLE =================
	@PutMapping("/{id}")
	@Operation(summary = "Update vehicle details", description = "Updates vehicle information based on ID")
	public ResponseEntity<ResponseMessage<Vehicle>> updateVehicle(@PathVariable Long id, @RequestBody Vehicle vehicle) {
		Vehicle updatedVehicle = vehicleService.updateVehicle(id, vehicle);
		if (updatedVehicle == null) {
			throw new VehicleNotFoundException("Vehicle not found for update with ID: " + id);
		}
		return ResponseEntity.ok(new ResponseMessage<>(HttpStatus.OK, "Vehicle updated successfully!", updatedVehicle));
	}

	// ================= DELETE VEHICLE =================
	@DeleteMapping("/{id}")
	@Operation(summary = "Delete vehicle", description = "Deletes a vehicle from the system using its ID")
	public ResponseEntity<ResponseMessage<String>> deleteVehicle(@PathVariable Long id) {
		vehicleService.deleteVehicle(id);
		return ResponseEntity.ok(new ResponseMessage<>(HttpStatus.OK, "Vehicle deleted successfully!"));
	}
}

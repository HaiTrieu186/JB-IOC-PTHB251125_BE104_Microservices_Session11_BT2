package re.edu.pharmacyservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.edu.pharmacyservice.dto.request.MedicineUpdateRequest;
import re.edu.pharmacyservice.dto.response.ApiResponse;
import re.edu.pharmacyservice.entity.Medicine;
import re.edu.pharmacyservice.service.PharmacyServiceImpl;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/medicines")
public class PharmacyController {
    private final PharmacyServiceImpl pharmacyService;

    @GetMapping("/{id}")
    private ResponseEntity<?> getMedicineById(
            @PathVariable Long id
    ) {
        Medicine m = pharmacyService.getMedicineById(id);

        ApiResponse<Medicine> response = ApiResponse.success(
                "Lấy thông tin thuốc id: "+id+" thành công!",
                m
        );

        return ResponseEntity.ok().body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateMedicine(
            @PathVariable Long id,
            @Valid @RequestBody MedicineUpdateRequest request
    ) {
        Medicine updatedMedicine = pharmacyService.updateMedicine(id, request);

        ApiResponse<Medicine> response = ApiResponse.success(
                "Cập nhật thông tin thuốc thành công!",
                updatedMedicine
        );

        return ResponseEntity.ok(response);
    }
}

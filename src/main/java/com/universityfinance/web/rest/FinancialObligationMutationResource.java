package com.universityfinance.web.rest;

import com.universityfinance.service.FinancialObligationMutationService;
import com.universityfinance.service.dto.UpdateObligationAmountRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/financial-obligation-operations")
@RequiredArgsConstructor
public class FinancialObligationMutationResource {

    private final FinancialObligationMutationService financialObligationMutationService;

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> updateAmount() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteObligation(@PathVariable Long id) {
        financialObligationMutationService.deleteObligation(id);

        return ResponseEntity.noContent().build();
    }
}

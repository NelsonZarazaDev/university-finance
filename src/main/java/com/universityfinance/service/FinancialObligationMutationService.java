package com.universityfinance.service;

import com.universityfinance.domain.FinancialObligation;
import com.universityfinance.repository.FinancialObligationLockRepository;
import com.universityfinance.repository.FinancialObligationRepository;
import com.universityfinance.repository.PaymentBalanceRepository;
import jakarta.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class FinancialObligationMutationService {

    //    Atributo de clase inmutable
    private final PaymentBalanceRepository paymentBalanceRepository;
    private final FinancialObligationLockRepository financialObligationLockRepository;
    private final FinancialObligationRepository financialObligationRepository;

    private void validateNoPayments(Long obligationId) {
        BigDecimal totalPaid = paymentBalanceRepository.sumPaymentsByObligationId(obligationId);
        if (totalPaid.compareTo(BigDecimal.ZERO) > 0) {
            throw new IllegalStateException("Cannot modify a financial obligation with registered payments");
        }
    }

    private FinancialObligation getLockedObligation(Long obligationId) {
        FinancialObligation obligation = financialObligationLockRepository
            .findByIdForUpdate(obligationId)
            .orElseThrow(() -> new EntityNotFoundException("No encontrada"));
        return obligation;
    }

    private void validateNewAmount(BigDecimal newAmount) {
        if (newAmount == null || newAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("error es nullo y menor a 0");
        }
    }

    public void updateAmount(Long obligationId, BigDecimal newAmount) {
        validateNewAmount(newAmount);
        FinancialObligation lockedObligartion = getLockedObligation(obligationId);
        validateNoPayments(obligationId);
        lockedObligartion.setAmount(newAmount);
    }

    public void deleteObligation(Long obligationId) {
        FinancialObligation lockedObligartion = getLockedObligation(obligationId);
        validateNoPayments(obligationId);
        financialObligationRepository.delete(lockedObligartion);
    }
}

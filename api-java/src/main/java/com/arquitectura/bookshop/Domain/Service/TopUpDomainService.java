package com.arquitectura.bookshop.Domain.Service;

import com.arquitectura.bookshop.Domain.Exceptions.*;
import com.arquitectura.bookshop.Domain.Model.MemberShipCard;
import com.arquitectura.bookshop.Domain.Model.User;
import java.math.BigDecimal;
import java.util.Objects;
import org.springframework.stereotype.Service;

@Service
public class TopUpDomainService {

    public static final BigDecimal MIN_TOPUP = new BigDecimal("50000");
    public static final BigDecimal MAX_TOPUP = new BigDecimal("200000");

    /**
     * Valida que el top-up cumpla políticas y pertenencia.
     * @return resultado con el nuevo saldo (no lo persiste, solo calcula)
     */
    public TopUpOutcome validateAndPreviewTopUp(User user, MemberShipCard card, BigDecimal amount) {
        if (user == null || user.getId() == null) throw new NotFoundException("user");
        if (card == null) throw new NotFoundException("membershipCard");
        if (!Objects.equals(card.getUserId(), user.getId())) throw new ForbiddenException("Card does not belong to user");
        if (!"ACTIVE".equalsIgnoreCase(card.getStatus())) throw new ValidationException("Card is not ACTIVE");
        if (amount == null) throw new ValidationException("Amount is required");
        if (amount.compareTo(MIN_TOPUP) < 0 || amount.compareTo(MAX_TOPUP) > 0)
            throw new ValidationException("Top-up amount must be between 50,000 and 200,000");

        TopUpOutcome out = new TopUpOutcome();
        out.setNewBalance(card.getAvailableAmount() == null ? amount : card.getAvailableAmount().add(amount));
        return out;
    }
}

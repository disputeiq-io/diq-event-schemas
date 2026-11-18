package io.disputeiq.events.v1;

import java.util.Objects;

/** Contract matching {@code schemas/dispute/dispute-case-filed-v1.avsc}. */
public record DisputeCaseFiledEvent(
        String eventId,
        String tenantId,
        String caseId,
        String networkCaseId,
        String merchantName,
        String reasonCode,
        long amountCents,
        String currency,
        String state,
        String occurredAt) {

    public DisputeCaseFiledEvent {
        Objects.requireNonNull(eventId, "eventId must not be null");
        Objects.requireNonNull(tenantId, "tenantId must not be null");
        Objects.requireNonNull(caseId, "caseId must not be null");
        Objects.requireNonNull(occurredAt, "occurredAt must not be null");
    }
}

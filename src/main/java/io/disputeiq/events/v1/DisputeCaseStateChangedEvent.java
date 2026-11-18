package io.disputeiq.events.v1;

import java.util.Objects;

/** Contract matching {@code schemas/dispute/dispute-case-state-changed-v1.avsc}. */
public record DisputeCaseStateChangedEvent(
        String eventId,
        String tenantId,
        String caseId,
        String previousState,
        String newState,
        String note,
        String occurredAt) {

    public DisputeCaseStateChangedEvent {
        Objects.requireNonNull(eventId, "eventId must not be null");
        Objects.requireNonNull(tenantId, "tenantId must not be null");
        Objects.requireNonNull(caseId, "caseId must not be null");
        Objects.requireNonNull(previousState, "previousState must not be null");
        Objects.requireNonNull(newState, "newState must not be null");
        Objects.requireNonNull(occurredAt, "occurredAt must not be null");
    }
}

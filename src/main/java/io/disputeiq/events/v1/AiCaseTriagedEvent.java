package io.disputeiq.events.v1;

import java.util.Objects;

/** Contract matching {@code schemas/ai/ai-case-triaged-v1.avsc}. */
public record AiCaseTriagedEvent(
        String eventId,
        String tenantId,
        String caseId,
        String reasonCode,
        String decision,
        double confidenceScore,
        String promptVersion,
        String occurredAt) {

    public AiCaseTriagedEvent {
        Objects.requireNonNull(eventId, "eventId must not be null");
        Objects.requireNonNull(tenantId, "tenantId must not be null");
        Objects.requireNonNull(caseId, "caseId must not be null");
        Objects.requireNonNull(decision, "decision must not be null");
        Objects.requireNonNull(occurredAt, "occurredAt must not be null");
    }
}

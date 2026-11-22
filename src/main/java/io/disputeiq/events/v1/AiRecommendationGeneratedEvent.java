package io.disputeiq.events.v1;

import java.util.List;
import java.util.Objects;

/** Contract matching {@code schemas/ai/ai-recommendation-generated-v1.avsc}. */
public record AiRecommendationGeneratedEvent(
        String eventId,
        String tenantId,
        String recommendationId,
        String caseId,
        String decision,
        double confidenceScore,
        double groundednessScore,
        List<String> citationRuleCodes,
        String promptVersion,
        String occurredAt) {

    public AiRecommendationGeneratedEvent {
        Objects.requireNonNull(eventId, "eventId must not be null");
        Objects.requireNonNull(tenantId, "tenantId must not be null");
        Objects.requireNonNull(recommendationId, "recommendationId must not be null");
        Objects.requireNonNull(caseId, "caseId must not be null");
        Objects.requireNonNull(decision, "decision must not be null");
        Objects.requireNonNull(occurredAt, "occurredAt must not be null");
        citationRuleCodes = citationRuleCodes == null ? List.of() : List.copyOf(citationRuleCodes);
    }
}

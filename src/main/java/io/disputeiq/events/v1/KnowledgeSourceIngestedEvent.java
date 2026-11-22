package io.disputeiq.events.v1;

import java.util.Objects;

/** Contract matching {@code schemas/knowledge/knowledge-source-ingested-v1.avsc}. */
public record KnowledgeSourceIngestedEvent(
        String eventId,
        String tenantId,
        String chunkId,
        String ruleCode,
        String reasonCode,
        String sourceType,
        String contentSha256,
        String occurredAt) {

    public KnowledgeSourceIngestedEvent {
        Objects.requireNonNull(eventId, "eventId must not be null");
        Objects.requireNonNull(tenantId, "tenantId must not be null");
        Objects.requireNonNull(chunkId, "chunkId must not be null");
        Objects.requireNonNull(ruleCode, "ruleCode must not be null");
        Objects.requireNonNull(occurredAt, "occurredAt must not be null");
    }
}

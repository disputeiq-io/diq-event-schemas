package io.disputeiq.events.v1;

import java.util.Map;
import java.util.Objects;

/** Contract matching {@code schemas/document/document-evidence-extracted-v1.avsc}. */
public record DocumentEvidenceExtractedEvent(
        String eventId,
        String tenantId,
        String documentId,
        String caseId,
        String documentType,
        String objectKey,
        String redactedSummary,
        int maskedPanCount,
        int piiRedactedCount,
        Map<String, String> extractedFields,
        String occurredAt) {

    public DocumentEvidenceExtractedEvent {
        Objects.requireNonNull(eventId, "eventId must not be null");
        Objects.requireNonNull(tenantId, "tenantId must not be null");
        Objects.requireNonNull(documentId, "documentId must not be null");
        Objects.requireNonNull(caseId, "caseId must not be null");
        Objects.requireNonNull(objectKey, "objectKey must not be null");
        Objects.requireNonNull(occurredAt, "occurredAt must not be null");
        extractedFields = extractedFields == null ? Map.of() : Map.copyOf(extractedFields);
    }
}

package io.disputeiq.events.v1;

import java.util.Objects;

/** Contract matching {@code schemas/document/document-evidence-presigned-v1.avsc}. */
public record DocumentEvidencePresignedEvent(
        String eventId,
        String tenantId,
        String documentId,
        String caseId,
        String fileName,
        String documentType,
        String objectKey,
        String occurredAt) {

    public DocumentEvidencePresignedEvent {
        Objects.requireNonNull(eventId, "eventId must not be null");
        Objects.requireNonNull(tenantId, "tenantId must not be null");
        Objects.requireNonNull(documentId, "documentId must not be null");
        Objects.requireNonNull(caseId, "caseId must not be null");
        Objects.requireNonNull(objectKey, "objectKey must not be null");
        Objects.requireNonNull(occurredAt, "occurredAt must not be null");
    }
}

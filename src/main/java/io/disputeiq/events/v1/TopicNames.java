package io.disputeiq.events.v1;

/** Canonical Kafka topic names and DLQ derivation helpers for DisputeIQ events. */
public final class TopicNames {

    public static final String DISPUTE_CASE_FILED_V1 = "dispute.case.filed.v1";
    public static final String DISPUTE_CASE_STATE_CHANGED_V1 = "dispute.case.state-changed.v1";
    public static final String DOCUMENT_EVIDENCE_PRESIGNED_V1 = "document.evidence.presigned.v1";
    public static final String DOCUMENT_EVIDENCE_EXTRACTED_V1 = "document.evidence.extracted.v1";
    public static final String KNOWLEDGE_SOURCE_INGESTED_V1 = "knowledge.source.ingested.v1";
    public static final String AI_CASE_TRIAGED_V1 = "ai.case.triaged.v1";
    public static final String AI_RECOMMENDATION_GENERATED_V1 = "ai.recommendation.generated.v1";

    private TopicNames() {}

    /** Derives the canonical Dead Letter Queue topic name for a base topic. */
    public static String dlqTopic(String baseTopic) {
        if (baseTopic == null || baseTopic.isBlank()) {
            throw new IllegalArgumentException("baseTopic must not be blank");
        }
        return baseTopic.endsWith(".dlq") ? baseTopic : baseTopic + ".dlq";
    }
}

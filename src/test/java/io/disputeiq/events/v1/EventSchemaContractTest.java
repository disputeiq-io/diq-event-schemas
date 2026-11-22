package io.disputeiq.events.v1;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.lang.reflect.RecordComponent;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.Test;

class EventSchemaContractTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void avroSchemasMatchJavaRecordFields() throws Exception {
        assertSchemaMatchesRecord(
                "/avro/dispute/dispute-case-filed-v1.avsc", DisputeCaseFiledEvent.class);
        assertSchemaMatchesRecord(
                "/avro/dispute/dispute-case-state-changed-v1.avsc",
                DisputeCaseStateChangedEvent.class);
        assertSchemaMatchesRecord(
                "/avro/document/document-evidence-presigned-v1.avsc",
                DocumentEvidencePresignedEvent.class);
        assertSchemaMatchesRecord(
                "/avro/document/document-evidence-extracted-v1.avsc",
                DocumentEvidenceExtractedEvent.class);
        assertSchemaMatchesRecord(
                "/avro/knowledge/knowledge-source-ingested-v1.avsc",
                KnowledgeSourceIngestedEvent.class);
        assertSchemaMatchesRecord("/avro/ai/ai-case-triaged-v1.avsc", AiCaseTriagedEvent.class);
        assertSchemaMatchesRecord(
                "/avro/ai/ai-recommendation-generated-v1.avsc",
                AiRecommendationGeneratedEvent.class);
    }

    @Test
    void topicAndCloudEventContractsSerializeCleanly() throws Exception {
        assertThat(TopicNames.dlqTopic(TopicNames.DISPUTE_CASE_FILED_V1))
                .isEqualTo("dispute.case.filed.v1.dlq");
        assertThat(TopicNames.dlqTopic("already.dlq")).isEqualTo("already.dlq");
        assertThatThrownBy(() -> TopicNames.dlqTopic(" "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(CloudEventHeaders.CE_SPECVERSION).isEqualTo("ce_specversion");
        assertThat(CloudEventHeaders.SPECVERSION_1_0).isEqualTo("1.0");

        DisputeCaseFiledEvent filed =
                new DisputeCaseFiledEvent(
                        "evt-1",
                        "11111111-1111-1111-1111-111111111111",
                        "case-1",
                        "VROL-9001",
                        "Apex Electronics",
                        "10.4",
                        49900L,
                        "USD",
                        "OPEN",
                        "2026-11-18T10:00:00Z");
        DisputeCaseStateChangedEvent changed =
                new DisputeCaseStateChangedEvent(
                        "evt-2",
                        "11111111-1111-1111-1111-111111111111",
                        "case-1",
                        "OPEN",
                        "INVESTIGATING",
                        "Analyst triage",
                        "2026-11-18T10:05:00Z");
        DocumentEvidencePresignedEvent presigned =
                new DocumentEvidencePresignedEvent(
                        "evt-3",
                        "11111111-1111-1111-1111-111111111111",
                        "doc-1",
                        "case-1",
                        "receipt.pdf",
                        "RECEIPT",
                        "tenants/111/doc-1/receipt.pdf",
                        "2026-11-18T10:06:00Z");
        DocumentEvidenceExtractedEvent extracted =
                new DocumentEvidenceExtractedEvent(
                        "evt-4",
                        "11111111-1111-1111-1111-111111111111",
                        "doc-1",
                        "case-1",
                        "RECEIPT",
                        "tenants/111/doc-1/receipt.pdf",
                        "Masked PAN ****-****-****-1111",
                        1,
                        1,
                        Map.of("merchant", "Apex Electronics"),
                        "2026-11-18T10:07:00Z");
        DocumentEvidenceExtractedEvent nullFields =
                new DocumentEvidenceExtractedEvent(
                        "evt-5",
                        "11111111-1111-1111-1111-111111111111",
                        "doc-2",
                        "case-1",
                        "RECEIPT",
                        "tenants/111/doc-2/receipt.pdf",
                        "Clean",
                        0,
                        0,
                        null,
                        "2026-11-18T10:08:00Z");

        assertThat(nullFields.extractedFields()).isEmpty();
        assertThat(
                        objectMapper.readValue(
                                objectMapper.writeValueAsString(filed),
                                DisputeCaseFiledEvent.class))
                .isEqualTo(filed);
        assertThat(
                        objectMapper.readValue(
                                objectMapper.writeValueAsString(changed),
                                DisputeCaseStateChangedEvent.class))
                .isEqualTo(changed);
        assertThat(
                        objectMapper.readValue(
                                objectMapper.writeValueAsString(presigned),
                                DocumentEvidencePresignedEvent.class))
                .isEqualTo(presigned);
        assertThat(
                        objectMapper.readValue(
                                objectMapper.writeValueAsString(extracted),
                                DocumentEvidenceExtractedEvent.class))
                .isEqualTo(extracted);

        KnowledgeSourceIngestedEvent ingested =
                new KnowledgeSourceIngestedEvent(
                        "evt-6",
                        "00000000-0000-0000-0000-000000000000",
                        "chunk-1",
                        "RULE-VISA-10.4-CE30",
                        "10.4-CARD-ABSENT-FRAUD",
                        "NETWORK_RULEBOOK",
                        "sha256-abc",
                        "2026-11-18T10:10:00Z");
        AiCaseTriagedEvent triaged =
                new AiCaseTriagedEvent(
                        "evt-7",
                        "11111111-1111-1111-1111-111111111111",
                        "case-1",
                        "10.4-CARD-ABSENT-FRAUD",
                        "RECOMMEND_REPRESENTMENT",
                        0.94,
                        "triage-v1",
                        "2026-11-18T10:11:00Z");
        AiRecommendationGeneratedEvent recommended =
                new AiRecommendationGeneratedEvent(
                        "evt-8",
                        "11111111-1111-1111-1111-111111111111",
                        "rec-1",
                        "case-1",
                        "RECOMMEND_REPRESENTMENT",
                        0.94,
                        1.0,
                        List.of("RULE-VISA-10.4-CE30"),
                        "triage-v1",
                        "2026-11-18T10:12:00Z");
        AiRecommendationGeneratedEvent nullCitations =
                new AiRecommendationGeneratedEvent(
                        "evt-9",
                        "11111111-1111-1111-1111-111111111111",
                        "rec-2",
                        "case-1",
                        "ACCEPT_LIABILITY",
                        0.8,
                        1.0,
                        null,
                        "triage-v1",
                        "2026-11-18T10:13:00Z");

        assertThat(nullCitations.citationRuleCodes()).isEmpty();
        assertThat(TopicNames.KNOWLEDGE_SOURCE_INGESTED_V1)
                .isEqualTo("knowledge.source.ingested.v1");
        assertThat(TopicNames.AI_CASE_TRIAGED_V1).isEqualTo("ai.case.triaged.v1");
        assertThat(TopicNames.AI_RECOMMENDATION_GENERATED_V1)
                .isEqualTo("ai.recommendation.generated.v1");
        assertThat(
                        objectMapper.readValue(
                                objectMapper.writeValueAsString(ingested),
                                KnowledgeSourceIngestedEvent.class))
                .isEqualTo(ingested);
        assertThat(
                        objectMapper.readValue(
                                objectMapper.writeValueAsString(triaged), AiCaseTriagedEvent.class))
                .isEqualTo(triaged);
        assertThat(
                        objectMapper.readValue(
                                objectMapper.writeValueAsString(recommended),
                                AiRecommendationGeneratedEvent.class))
                .isEqualTo(recommended);
    }

    private void assertSchemaMatchesRecord(String resourcePath, Class<? extends Record> recordType)
            throws Exception {
        try (InputStream stream = getClass().getResourceAsStream(resourcePath)) {
            assertThat(stream).as("Missing resource %s", resourcePath).isNotNull();
            JsonNode schema = objectMapper.readTree(stream);
            assertThat(schema.get("namespace").asText()).isEqualTo("io.disputeiq.events.v1");
            assertThat(schema.get("name").asText()).isEqualTo(recordType.getSimpleName());

            List<String> schemaFields =
                    StreamSupport.stream(schema.get("fields").spliterator(), false)
                            .map(node -> node.get("name").asText())
                            .toList();
            List<String> recordFields =
                    Arrays.stream(recordType.getRecordComponents())
                            .map(RecordComponent::getName)
                            .toList();
            assertThat(schemaFields).containsExactlyElementsOf(recordFields);
        }
    }
}

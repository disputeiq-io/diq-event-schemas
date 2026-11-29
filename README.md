# diq-event-schemas

Versioned Kafka event contracts, CloudEvents headers, and schema compatibility checks for **DisputeIQ** (`io.disputeiq.events.v1`).

## Key Contracts

- **Events (`v1`)**: `DisputeCaseFiledEvent`, `DisputeCaseStateChangedEvent`, `DocumentEvidencePresignedEvent`, `DocumentEvidenceExtractedEvent`, `KnowledgeSourceIngestedEvent`, `AiCaseTriagedEvent`, `AiRecommendationGeneratedEvent`.
- **Messaging Metadata**: `CloudEventHeaders`, `TopicNames`.

## Build & Publish to Maven Local

```powershell
Set-Location D:\Projects\disputeiq\diq-event-schemas
.\gradlew.bat check publishToMavenLocal --no-daemon
```

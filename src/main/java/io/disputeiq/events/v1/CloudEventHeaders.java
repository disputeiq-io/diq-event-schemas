package io.disputeiq.events.v1;

/** CloudEvents 1.0 header names required on DisputeIQ Kafka records and event envelopes. */
public final class CloudEventHeaders {

    public static final String CE_SPECVERSION = "ce_specversion";
    public static final String SPECVERSION_1_0 = "1.0";
    public static final String CE_ID = "ce_id";
    public static final String CE_SOURCE = "ce_source";
    public static final String CE_TYPE = "ce_type";
    public static final String CE_TIME = "ce_time";
    public static final String CE_DATACONTENTTYPE = "ce_datacontenttype";
    public static final String TENANT_ID = "tenant_id";
    public static final String TRACEPARENT = "traceparent";

    private CloudEventHeaders() {}
}
